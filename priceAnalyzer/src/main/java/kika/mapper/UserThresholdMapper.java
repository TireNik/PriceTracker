package kika.mapper;

import kika.dto.UserThresholdResponseDto;
import kika.model.UserThreshold;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserThresholdMapper {

    UserThresholdResponseDto toDto(UserThreshold userThreshold);

}
