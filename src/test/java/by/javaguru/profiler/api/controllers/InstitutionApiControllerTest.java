package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.api.exception.InstitutionNotFoundException;
import by.javaguru.profiler.usecasses.InstitutionService;
import by.javaguru.profiler.usecasses.dto.InstitutionRequestDto;
import by.javaguru.profiler.usecasses.dto.InstitutionResponseDto;
import by.javaguru.profiler.util.InstitutionsTestData;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = InstitutionApiController.class)
@AutoConfigureMockMvc(addFilters = false)
class InstitutionApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private InstitutionService institutionService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturn200WhenGettingInstitutionsList() throws Exception {
        List<InstitutionResponseDto> institutions = List.of(InstitutionsTestData.createInstitutionResponseDto().build());
        when(institutionService.getInstitutions()).thenReturn(institutions);

        mockMvc.perform(MockMvcRequestBuilders.get(InstitutionsTestData.INSTITUTION_URL_TEMPLATE))
                .andDo(print())
                .andExpectAll(
                        status().isOk(),
                        content().contentType(MediaType.APPLICATION_JSON),
                        content().json(objectMapper.writeValueAsString(institutions))
                );
    }

    @Test
    void shouldReturnExpectedInstitutionResponse() throws Exception {
        List<InstitutionResponseDto> institutions = List.of(InstitutionsTestData.createInstitutionResponseDto().build());
        InstitutionResponseDto expectedInstitution = institutions.get(0);

        when(institutionService.getInstitutions()).thenReturn(institutions);

        mockMvc.perform(MockMvcRequestBuilders.get(InstitutionsTestData.INSTITUTION_URL_TEMPLATE))
                .andDo(print())
                .andExpect(jsonPath("$[0].name").value(expectedInstitution.name()))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReturnExpectedJsonResponseForInstitutionsList() throws Exception {
        List<InstitutionResponseDto> institutionResponseDtoList = List.of(InstitutionsTestData.createInstitutionResponseDto().build());
        String expectedJson = objectMapper.writeValueAsString(institutionResponseDtoList);

        when(institutionService.getInstitutions()).thenReturn(institutionResponseDtoList);

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.get(InstitutionsTestData.INSTITUTION_URL_TEMPLATE))
                .andDo(print())
                .andReturn();

        String resultJson = mvcResult.getResponse().getContentAsString();
        assertEquals(resultJson, expectedJson);
    }

    @Test
    void shouldInvokeInstitutionServiceWhenGettingInstitutionsList() throws Exception {
        List<InstitutionResponseDto> institutionResponseDtoList = List.of(InstitutionsTestData.createInstitutionResponseDto().build());
        when(institutionService.getInstitutions()).thenReturn(institutionResponseDtoList);

        mockMvc.perform(MockMvcRequestBuilders.get(InstitutionsTestData.INSTITUTION_URL_TEMPLATE));

        verify(institutionService, times(1)).getInstitutions();
    }

    @Test
    void givenInstitutionCorrectInputSuccessSave() throws Exception {
        InstitutionRequestDto institutionRequestDto = InstitutionsTestData.createInstitutionRequestDto().build();
        InstitutionResponseDto institutionResponseDto = InstitutionsTestData.createInstitutionResponseDto().build();
        String expectedJson = objectMapper.writeValueAsString(institutionResponseDto);

        when(institutionService.save(institutionRequestDto)).thenReturn(institutionResponseDto);

        MvcResult mvcResult = mockMvc.perform(
                        MockMvcRequestBuilders.post(InstitutionsTestData.INSTITUTION_URL_TEMPLATE)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsBytes(institutionRequestDto)))
                .andExpect(status().isCreated())
                .andDo(print())
                .andReturn();

        String resultJson = mvcResult.getResponse().getContentAsString();

        assertEquals(expectedJson, resultJson);
    }

    @Test
    void shouldDeleteInstitutionAndReturnOk() throws Exception {
        Long institutionId = 1L;
        doNothing().when(institutionService).deleteById(institutionId);

        mockMvc.perform(MockMvcRequestBuilders.delete(InstitutionsTestData.INSTITUTION_URL_TEMPLATE + "/{id}", institutionId))
                .andDo(print())
                .andExpect(status().isNoContent());

        verify(institutionService, times(1)).deleteById(institutionId);
    }

    @Test
    void shouldReturnNotFoundWhenDeletingNonExistentInstitution() throws Exception {
        Long nonExistentId = 999L;

        doThrow(new InstitutionNotFoundException(String.format("Institution with id %s not found", nonExistentId)))
                .when(institutionService).deleteById(nonExistentId);

        mockMvc.perform(MockMvcRequestBuilders.delete(InstitutionsTestData.INSTITUTION_URL_TEMPLATE + "/{id}", nonExistentId))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.statusCode").value(404))
                .andExpect(jsonPath("$.message").value("Institution with id 999 not found"))
                .andExpect(jsonPath("$.timeStamp").exists());

        verify(institutionService, times(1)).deleteById(nonExistentId);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "12.5", "true", "null"})
    void shouldReturnBadRequestForInvalidIdFormats(String invalidId) throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.delete(InstitutionsTestData.INSTITUTION_URL_TEMPLATE + "/{id}", invalidId))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.statusCode").value(400))
                .andExpect(jsonPath("$.message").value(containsString("Parameter 'id' should be of type 'Long'")))
                .andExpect(jsonPath("$.message").value(containsString(String.format("value '%s'", invalidId))))
                .andExpect(jsonPath("$.timeStamp").exists());

        verify(institutionService, never()).deleteById(anyLong());
    }
}