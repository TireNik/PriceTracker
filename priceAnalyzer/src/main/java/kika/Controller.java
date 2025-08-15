package kika;

import kika.dto.UserThresholdDto;
import kika.dto.UserThresholdResponseDto;
import kika.service.ThresholdService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tracker")
@RequiredArgsConstructor
@Slf4j
public class Controller {

    private final ThresholdService thresholdService;

    @PostMapping("/threshold")
    public UserThresholdResponseDto setThreshold(@RequestBody UserThresholdDto dto) {
        UserThresholdResponseDto response = thresholdService.setThreshold(dto);
        log.info("Установлен порог для продукта {}, от пользователя {}", dto.getProductId(), dto.getUserId());
        return response;
    }
}
