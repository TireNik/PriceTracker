package kika.service;

import kika.dto.UserThresholdDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Random;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserSimulatorService {
    private final RestTemplate restTemplate = new RestTemplate();
    private final Random random = new Random();
    private final static String GATEWAY_URL = "http://localhost:8080/tracker/threshold";

    @Scheduled(fixedRate = 10000)
    public void simulateUser() {
        Long userId = (long) (random.nextInt(10) + 1);
        Long productId = (long) (random.nextInt(15) + 1);
        Double threshold = 50 + random.nextDouble() * 50;

        UserThresholdDto dto = new UserThresholdDto(userId, threshold, productId);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<UserThresholdDto> request = new HttpEntity<>(dto, headers);

        try {
            restTemplate.postForEntity(GATEWAY_URL, request, UserThresholdDto.class);
            log.info("Успешно отправлено сообщение для пользователя {} с порогом {} на продукт {}", userId, threshold, productId);
        } catch (Exception e) {
            log.error("Ошибка при отправке сообщения для пользователя {} с порогом {} на продукт {}", userId, threshold, productId, e);
        }
    }
}
