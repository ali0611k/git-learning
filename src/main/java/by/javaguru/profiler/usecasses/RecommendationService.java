package by.javaguru.profiler.usecasses;

import by.javaguru.profiler.usecasses.dto.RecommendationRequestDto;
import by.javaguru.profiler.usecasses.dto.RecommendationResponseDto;

import java.util.List;

public interface RecommendationService {

    List<RecommendationResponseDto> getByCvUuid(String uuid);
    List<RecommendationResponseDto> add(String uuid, List<RecommendationRequestDto> dto);
    List<RecommendationResponseDto> update(String uuid, List<RecommendationRequestDto> dto);
    void deleteByCvUuid(String uuid);

}
