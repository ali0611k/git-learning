package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.usecasses.DegreeService;
import by.javaguru.profiler.usecasses.dto.DegreeResponseDto;
import by.javaguru.profiler.util.DegreeTestData;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = DegreeApiController.class)
@AutoConfigureMockMvc(addFilters = false)
public class DegreeApiControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private DegreeService degreeService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturn200WhenGettingDegrees() throws Exception {
        List<DegreeResponseDto> degreeResponseDtos = List.of(DegreeTestData.createDegreeResponseDto().build());
        when(degreeService.getDegrees()).thenReturn(degreeResponseDtos);

        mockMvc.perform(MockMvcRequestBuilders.get(DegreeTestData.DEGREE_URL_TEMPLATE))
                .andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    void shouldReturnExpectedDegreeResponse() throws Exception {
        List<DegreeResponseDto> degreeResponseDtos = List.of(DegreeTestData.createDegreeResponseDto().build());
        DegreeResponseDto expectedDegree = degreeResponseDtos.get(0);

        when(degreeService.getDegrees()).thenReturn(degreeResponseDtos);

        mockMvc.perform(MockMvcRequestBuilders.get(DegreeTestData.DEGREE_URL_TEMPLATE))
                .andDo(print())
                .andExpect(jsonPath("$[0].name").value(expectedDegree.name()))
                .andExpect(status().isOk());
    }
    @Test
    void shouldReturnExpectedJsonResponseForDegreeList() throws Exception {
        List<DegreeResponseDto> degreeResponseDtos = List.of(DegreeTestData.createDegreeResponseDto().build());
        String expectedJson = objectMapper.writeValueAsString(degreeResponseDtos);

        when(degreeService.getDegrees()).thenReturn(degreeResponseDtos);

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.get(DegreeTestData.DEGREE_URL_TEMPLATE))
                .andDo(print())
                .andReturn();

        String resultJson = mvcResult.getResponse().getContentAsString();
        assertEquals(expectedJson, resultJson);
    }

    @Test
    void shouldInvokeDegreeServiceWhenGettingDegreesList() throws Exception {
        List<DegreeResponseDto> degreeResponseDtos = List.of(DegreeTestData.createDegreeResponseDto().build());

        when(degreeService.getDegrees()).thenReturn(degreeResponseDtos);

        mockMvc.perform(MockMvcRequestBuilders.get(DegreeTestData.DEGREE_URL_TEMPLATE));
        verify(degreeService, times(1)).getDegrees();
    }

}
