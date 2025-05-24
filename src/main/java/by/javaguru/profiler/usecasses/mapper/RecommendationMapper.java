package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Recommendation;
import by.javaguru.profiler.usecasses.dto.RecommendationRequestDto;
import by.javaguru.profiler.usecasses.dto.RecommendationResponseDto;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        builder = @Builder(disableBuilder = true))
public interface RecommendationMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "phoneCode.id", source = "phoneCodeId")
    Recommendation fromDtoToEntity(RecommendationRequestDto dto);

    @Mapping(target = "phoneCodeId", source = "phoneCode.id")
    @Mapping(target = "phoneCode", source = "phoneCode.code")
    RecommendationResponseDto fromEntityToDto(Recommendation recommendations);

}
