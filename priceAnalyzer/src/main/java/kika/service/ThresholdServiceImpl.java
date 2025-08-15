package kika.service;

import kika.dto.UserThresholdDto;
import kika.dto.UserThresholdResponseDto;
import kika.mapper.UserThresholdMapper;
import kika.model.Product;
import kika.model.UserThreshold;
import kika.repository.ProductRepository;
import kika.repository.UserThresholdRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ThresholdServiceImpl implements ThresholdService {

    private final ProductRepository productRepository;
    private final UserThresholdMapper userThresholdMapper;
    private final UserThresholdRepository userThresholdRepository;

    @Override
    public UserThresholdResponseDto setThreshold(UserThresholdDto dto) {
        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("Продукт не найден"));


        UserThreshold userThreshold = userThresholdRepository.findByUserIdAndProductId(dto.getUserId(), dto.getProductId())
                        .orElse(new UserThreshold());

        userThreshold.setProduct(product);
        userThreshold.setThreshold(dto.getThreshold());
        userThreshold.setUserId(dto.getUserId());

        return userThresholdMapper.toDto(userThresholdRepository.save(userThreshold));
    }
}

