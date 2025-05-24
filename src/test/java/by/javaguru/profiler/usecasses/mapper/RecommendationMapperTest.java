package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Recommendation;
import by.javaguru.profiler.usecasses.dto.RecommendationRequestDto;
import by.javaguru.profiler.usecasses.dto.RecommendationResponseDto;
import by.javaguru.profiler.util.RecommendationTestData;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RecommendationMapperTest {
    private final RecommendationMapper mapper= Mappers.getMapper(RecommendationMapper.class);

    @Test
    void shouldMapCorrectlyAllFieldWhenInvokeToDto() {
        RecommendationRequestDto dto = RecommendationTestData.getValidRecommendationRequestDto();
        Recommendation recommendation= RecommendationTestData.getRecommendation(dto);

        RecommendationResponseDto responseDto=mapper.fromEntityToDto(recommendation);
        assertEquals(recommendation.getCompany(),responseDto.company());
        assertEquals(recommendation.getId(),responseDto.id());
    }

    @Test
    void shouldMapCorrectlyAllFieldWhenInvokeToEntity() {
        RecommendationRequestDto dto = RecommendationTestData.getValidRecommendationRequestDto();

        Recommendation recommendation=mapper.fromDtoToEntity(dto);
        assertEquals(dto.fullName(),recommendation.getFullName());
        assertEquals(dto.phoneCodeId(),recommendation.getPhoneCode().getId());
    }
}
