package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.persistence.model.CurriculumVitae;
import by.javaguru.profiler.persistence.model.Recommendation;
import by.javaguru.profiler.persistence.repository.CurriculumVitaeRepository;
import by.javaguru.profiler.usecasses.dto.RecommendationRequestDto;
import by.javaguru.profiler.usecasses.dto.RecommendationResponseDto;
import by.javaguru.profiler.usecasses.mapper.RecommendationMapper;
import by.javaguru.profiler.util.CurriculumVitaeTestData;
import by.javaguru.profiler.util.RecommendationTestData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static by.javaguru.profiler.util.RecommendationTestData.CV_UUID;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RecommendationServiceImplTest {

    @InjectMocks
    private RecommendationServiceImpl service;

    @Mock
    private RecommendationMapper mapper;

    @Mock
    private CurriculumVitaeRepository curriculumVitaeRepository;

    @Test
    void shoulReturnAllRecommendationWhenInvokeGetRecommendations() {
        RecommendationRequestDto requestDto = RecommendationTestData.getValidRecommendationRequestDto();
        RecommendationResponseDto responseDto = RecommendationTestData.getRecommendationResponseDto(requestDto);
        Recommendation recommendation = RecommendationTestData.getRecommendation(requestDto);
        List<Recommendation> list = List.of(recommendation);

        when(curriculumVitaeRepository.findAllRecommendationsByCvUuid(CV_UUID)).thenReturn(list);
        when(mapper.fromEntityToDto(recommendation)).thenReturn(responseDto);

        List<RecommendationResponseDto> result = service.getByCvUuid(CV_UUID);

        assertThat(result).extracting(RecommendationResponseDto::fullName).contains(recommendation.getFullName());
        assertEquals(1, result.size());
    }

    @Test
    void recommendationWhenAddThenSuccess() {
        RecommendationRequestDto dto = RecommendationTestData.getValidRecommendationRequestDto();
        Recommendation recommendation = RecommendationTestData.getRecommendation(dto);
        RecommendationResponseDto responseDto = RecommendationTestData.getRecommendationResponseDto(dto);

        List<RecommendationRequestDto> requestDtoList = List.of(dto);

        List<Recommendation> list = new ArrayList<>(List.of(recommendation));

        CurriculumVitae cv = CurriculumVitaeTestData.getValidCurriculumVitae();
        cv.setRecommendations(list);

        when(curriculumVitaeRepository.getReferenceByUuid(CV_UUID)).thenReturn(cv);
        when(mapper.fromDtoToEntity(dto)).thenReturn(recommendation);
        when(mapper.fromEntityToDto(recommendation)).thenReturn(responseDto);
        when(curriculumVitaeRepository.save(cv)).thenReturn(cv);

        List<RecommendationResponseDto> result = assertDoesNotThrow(() -> service.add(CV_UUID, requestDtoList));

        assertThat(result).hasSize(2);
        assertThat(result.get(0).fullName()).isEqualTo(dto.fullName());
    }

    @Test
    void shouldUpdateRecommendationsSuccessfully() {
        RecommendationRequestDto requestDto = RecommendationTestData.getValidRecommendationRequestDto();
        Recommendation recommendation = RecommendationTestData.getRecommendation(requestDto);
        RecommendationResponseDto expectedResponse = RecommendationTestData.getRecommendationResponseDto(requestDto);
        CurriculumVitae cv = CurriculumVitaeTestData.getValidCurriculumVitae();
        cv.setRecommendations(new ArrayList<>(List.of(new Recommendation())));

        when(curriculumVitaeRepository.getReferenceByUuid(CV_UUID)).thenReturn(cv);
        when(mapper.fromDtoToEntity(requestDto)).thenReturn(recommendation);
        when(mapper.fromEntityToDto(recommendation)).thenReturn(expectedResponse);
        when(curriculumVitaeRepository.save(cv)).thenReturn(cv);

        List<RecommendationResponseDto> actualResponses = assertDoesNotThrow(() ->
                service.update(CV_UUID, List.of(requestDto))
        );
        assertThat(actualResponses).hasSize(1);
        assertThat(actualResponses.get(0).fullName()).isEqualTo(requestDto.fullName());
        assertThat(cv.getRecommendations()).containsExactly(recommendation);
    }


    @Test
    void deleteByCvUuid_WhenRecommendationsExist_ThenSuccess() {
        Recommendation recommendation = RecommendationTestData.getRecommendation(
                RecommendationTestData.getValidRecommendationRequestDto());
        CurriculumVitae cv = CurriculumVitaeTestData.getValidCurriculumVitae();
        cv.setRecommendations(new ArrayList<>(List.of(recommendation)));

        when(curriculumVitaeRepository.getReferenceByUuid(CV_UUID)).thenReturn(cv);
        when(curriculumVitaeRepository.save(cv)).thenReturn(cv);

        assertDoesNotThrow(() -> service.deleteByCvUuid(CV_UUID));
        assertThat(cv.getRecommendations()).isEmpty();
    }
}
