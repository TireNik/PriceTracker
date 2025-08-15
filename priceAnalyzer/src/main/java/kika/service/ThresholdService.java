package kika.service;

import kika.dto.UserThresholdDto;
import kika.dto.UserThresholdResponseDto;

public interface ThresholdService {
    UserThresholdResponseDto setThreshold(UserThresholdDto dto);
}
