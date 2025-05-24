package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.usecasses.CurriculumVitaeService;
import by.javaguru.profiler.usecasses.PhoneCodeService;
import by.javaguru.profiler.usecasses.RecommendationService;
import by.javaguru.profiler.usecasses.dto.RecommendationRequestDto;
import by.javaguru.profiler.usecasses.dto.RecommendationResponseDto;
import by.javaguru.profiler.util.CurriculumVitaeTestData;
import by.javaguru.profiler.util.RecommendationTestData;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.List;

import static by.javaguru.profiler.util.RecommendationTestData.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = RecommendationApiController.class)
@AutoConfigureMockMvc(addFilters = false)
public class RecommendationApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RecommendationService service;

    @MockBean
    private PhoneCodeService phoneCodeService;

    @MockBean
    private CurriculumVitaeService curriculumVitaeService;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void initMock() {
        when(curriculumVitaeService.isCurriculumVitaeExists(anyString())).thenReturn(true);
    }

    @Test
    void getRecommendations_WhenValidUuid_ThenReturnsList() throws Exception {
        RecommendationRequestDto dto = RecommendationTestData.getValidRecommendationRequestDto();
        RecommendationResponseDto responseDto = RecommendationTestData.getRecommendationResponseDto(dto);

        when(service.getByCvUuid(CV_UUID)).thenReturn(List.of(responseDto));

        mockMvc.perform(get(CV_Recommendation_URL_TEMPLATE)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void shouldReturn201WhenCreateRecommendationAreSuccessful() throws Exception {
        RecommendationRequestDto requestDto = RecommendationTestData.getValidRecommendationRequestDto();
        RecommendationResponseDto responseDto = RecommendationTestData.getRecommendationResponseDto(requestDto);
        List<RecommendationResponseDto> responseDtoList = List.of(responseDto);
        List<RecommendationRequestDto> list = List.of(RecommendationTestData.getValidRecommendationRequestDto());

        when(phoneCodeService.isPhoneCodeExist(Mockito.anyLong()))
                .thenReturn(true);
        when(service.add(CurriculumVitaeTestData.CV_UUID, list))
                .thenReturn(responseDtoList);

        mockMvc.perform(post(CV_Recommendation_URL_TEMPLATE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(list)))
                .andDo(print())
                .andExpect(status().isCreated());
    }

    @Test
    void shouldReturn201WhenUpdateRecommendationIsSuccessful() throws Exception {
        RecommendationRequestDto requestDto = createRecommendationRequestDto().build();
        RecommendationResponseDto responseDto = getRecommendationResponseDto(requestDto);
        List<RecommendationResponseDto> responseDtoList = List.of(responseDto);
        List<RecommendationRequestDto> list = List.of(requestDto);

        Mockito.when(phoneCodeService.isPhoneCodeExist(Mockito.anyLong()))
                .thenReturn(true);
        when(service.update(CurriculumVitaeTestData.CV_UUID, (list)))
                .thenReturn(responseDtoList);

        mockMvc.perform(MockMvcRequestBuilders.put(CV_Recommendation_URL_TEMPLATE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(list)))
                .andDo(print())
                .andExpect(status().isCreated());
    }

    @Test
    void shouldDeleteRecommendationAndReturnOk() throws Exception {
        Mockito.when(phoneCodeService.isPhoneCodeExist(Mockito.anyLong()))
                .thenReturn(true);

        doNothing().when(service).deleteByCvUuid(CurriculumVitaeTestData.CV_UUID);

        mockMvc.perform(delete(CV_Recommendation_URL_TEMPLATE))
                .andExpect(status().isOk());

        verify(service, times(1)).deleteByCvUuid(CV_UUID);
    }

}