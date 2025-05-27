package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.usecasses.CurriculumVitaeService;
import by.javaguru.profiler.usecasses.DegreeService;
import by.javaguru.profiler.usecasses.EducationService;
import by.javaguru.profiler.usecasses.dto.EducationRequestDto;
import by.javaguru.profiler.usecasses.dto.EducationResponseDto;
import by.javaguru.profiler.util.CurriculumVitaeTestData;
import by.javaguru.profiler.util.EducationTestData;
import by.javaguru.profiler.util.MainEducationTestData;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = EducationApiController.class)
@AutoConfigureMockMvc(addFilters = false)
public class EducationApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private EducationService educationService;

    @MockBean
    private CurriculumVitaeService curriculumVitaeService;

    @MockBean
    private DegreeService degreeService;

    @Test
    void shouldReturn201AndExpectedResponseJsonWhenCreateEducationAreSuccessful() throws Exception {

        EducationRequestDto educationRequestDto = EducationTestData.createEducationRequestDto();
        EducationResponseDto response = EducationTestData.createEducationResponseDto();

        when(educationService.save(educationRequestDto, CurriculumVitaeTestData.CV_UUID)).thenReturn(response);
        when(degreeService.isDegreeExist(MainEducationTestData.DEGREE_ID)).thenReturn(true);
        setupCommonMockBehavior();

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.post(EducationTestData.CV_EDUCATION_URL_TEMPLATE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(educationRequestDto)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andReturn();
        ;

        String expectedJson = objectMapper.writeValueAsString(response);
        String resultJson = mvcResult.getResponse().getContentAsString();
        assertEquals(expectedJson, resultJson);
    }

    @Test
    void shouldReturn200WhenGetEducationByCvAreSuccessful() throws Exception {

        EducationResponseDto educationResponseDto = EducationTestData.createEducationResponseDto();

        when(educationService.getEducationByCvUuid(CurriculumVitaeTestData.CV_UUID)).thenReturn(educationResponseDto);
        setupCommonMockBehavior();

        mockMvc.perform(MockMvcRequestBuilders.get(EducationTestData.CV_EDUCATION_URL_TEMPLATE)
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk());
    }

    private void setupCommonMockBehavior() {
        when(curriculumVitaeService.isCurriculumVitaeExists(CurriculumVitaeTestData.CV_UUID)).thenReturn(true);
    }


}
