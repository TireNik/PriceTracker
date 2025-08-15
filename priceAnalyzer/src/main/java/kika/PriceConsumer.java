package kika;

import kika.dto.ProductPriceUpdateDto;
import kika.model.PriceHistory;
import kika.model.Product;
import kika.model.UserThreshold;
import kika.repository.PriceHistoryRepository;
import kika.repository.ProductRepository;
import kika.repository.UserThresholdRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class PriceConsumer {
    private final PriceHistoryRepository priceHistoryRepository;
    private final ProductRepository productRepository;
    private final UserThresholdRepository userThresholdRepository;

    @KafkaListener(topics = "price-updates", groupId = "price-updates-group")
    public void consumePrice(ProductPriceUpdateDto updateDto) {
        log.info("Получена новая цена: {}", updateDto);
        Product product = productRepository.findById(updateDto.getProductId())
                .orElseGet(() -> {
                    Product newProduct = new Product();
                    newProduct.setName(updateDto.getName());
                    return productRepository.save(newProduct);
                });

        PriceHistory priceHistory = new PriceHistory();
        priceHistory.setProduct(product);
        priceHistory.setPrice(updateDto.getPrice());
        priceHistory.setTimestamp(LocalDateTime.now());
        priceHistoryRepository.save(priceHistory);

        List<PriceHistory> priceHistoryList = priceHistoryRepository.findByProductIdOrderByTimestampDesc(product.getId());
        if (priceHistoryList.size() >= 5) {
            double avg = priceHistoryList.subList(0, 5).stream()
                    .mapToDouble(PriceHistory::getPrice)
                    .average()
                    .orElse(0);
            log.info("Средняя цена за последние 5 дней: {}", avg);
        }

        List<UserThreshold> userThresholdList = userThresholdRepository.findByProductId(product.getId());

        List<UserThreshold> toDelete = userThresholdList.stream()
                .filter(ut -> updateDto.getPrice() <= ut.getThreshold())
                .peek(ut -> log.info("Пользователь {} получил уведомление о цене {} для продукта {}",
                        ut.getUserId(), updateDto.getPrice(), product.getId()))
                .collect(Collectors.toList());

        userThresholdRepository.deleteAll(toDelete);
    }
}
