package kika.service;

import kika.dto.ProductPriceUpdateDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
@Slf4j
@RequiredArgsConstructor
public class DataCollectorService {

    private final KafkaTemplate<String, ProductPriceUpdateDto> kafkaTemplate;
    private final Random rand = new Random();

    @Scheduled(fixedRate = 6000)
    public void sendMessages() {
        List<ProductPriceUpdateDto> updates = getRandomProductPriceUpdates();
        updates.forEach(update -> kafkaTemplate.send("price-updates", update.getProductId().toString(), update));
        log.info("Sent {} цена продукта обновлена", updates.size());
    }

    private List<ProductPriceUpdateDto> getRandomProductPriceUpdates() {
        return IntStream.range(1, 6)
                .mapToObj(i -> new ProductPriceUpdateDto((long) i, "Product " + i, rand.nextDouble(100) + 1))
                .collect(Collectors.toList());
    }
}
