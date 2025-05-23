package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.api.exception.AboutNotFoundException;
import by.javaguru.profiler.usecasses.AboutService;
import by.javaguru.profiler.usecasses.CurriculumVitaeService;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static by.javaguru.profiler.util.AboutTestData.ABOUT_UUID_URL_TEMPLATE;
import static by.javaguru.profiler.util.AboutTestData.createAboutRequestDto;
import static by.javaguru.profiler.util.AboutTestData.createAboutResponseDto;
import static by.javaguru.profiler.util.CurriculumVitaeTestData.CV_UUID;
import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = AboutApiController.class)
@AutoConfigureMockMvc(addFilters = false)
public class AboutApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CurriculumVitaeService curriculumVitaeService;

    @MockBean
    private AboutService aboutService;

    @Test
    void shouldReturn200WhenGetAbout() throws Exception {

        when(curriculumVitaeService.isCurriculumVitaeExists(CV_UUID)).thenReturn(true);
        when(aboutService.get(CV_UUID)).thenReturn(any());

        mockMvc.perform(MockMvcRequestBuilders.get(ABOUT_UUID_URL_TEMPLATE, CV_UUID))
                .andDo(print())
                .andExpect(status().isOk());

    }

    @Test
    void shouldReturnExpectedAboutResponseJSON() throws Exception {
        AboutResponseDto aboutResponseDto = createAboutResponseDto().build();

        when(curriculumVitaeService.isCurriculumVitaeExists(CV_UUID)).thenReturn(true);
        when(aboutService.get(CV_UUID)).thenReturn(aboutResponseDto);

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.get(ABOUT_UUID_URL_TEMPLATE, CV_UUID))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String expectedJson = objectMapper.writeValueAsString(aboutResponseDto);
        String resultJson = mvcResult.getResponse().getContentAsString();
        assertEquals(expectedJson, resultJson);

    }

    @Test
    void shouldReturn404WhenGetAboutWithIncorrectUuid() throws Exception {

        String expectedString = String.format("CV with UUID %s not found!!!", CV_UUID);

        when(curriculumVitaeService.isCurriculumVitaeExists(CV_UUID)).thenReturn(false);

        mockMvc.perform(MockMvcRequestBuilders.get(ABOUT_UUID_URL_TEMPLATE, CV_UUID))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message", containsString(expectedString)));

    }

    @Test
    void shouldReturn204WhenNoAboutForCv() throws Exception {
        String expectedString = String.format("About for cv %s not found", CV_UUID);

        when(curriculumVitaeService.isCurriculumVitaeExists(CV_UUID)).thenReturn(true);
        when(aboutService.get(CV_UUID)).thenThrow(new AboutNotFoundException(expectedString));

        mockMvc.perform(MockMvcRequestBuilders.get(ABOUT_UUID_URL_TEMPLATE, CV_UUID))
                .andDo(print())
                .andExpect(status().isNoContent())
                .andExpect(jsonPath("$.message", containsString(expectedString)));

    }


    @Test
    void shouldReturn204WhenDeleteAbout() throws Exception {

        when(curriculumVitaeService.isCurriculumVitaeExists(CV_UUID)).thenReturn(true);

        mockMvc.perform(MockMvcRequestBuilders.delete(ABOUT_UUID_URL_TEMPLATE, CV_UUID))
                .andDo(print())
                .andExpect(status().isNoContent());

    }

    @Test
    void shouldReturn404WhenDeleteAboutWithWrongCv() throws Exception {
        String expectedString = String.format("\"CV with UUID %s not found!!!\"", CV_UUID);

        when(curriculumVitaeService.isCurriculumVitaeExists(CV_UUID)).thenReturn(false);

        mockMvc.perform(MockMvcRequestBuilders.delete(ABOUT_UUID_URL_TEMPLATE, CV_UUID))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(content().string(containsString(expectedString)));

    }

    @Test
    void shouldReturn201WhenUpdateAbout() throws Exception {
        AboutRequestDto aboutRequestDto = createAboutRequestDto().build();
        AboutResponseDto aboutResponseDto = createAboutResponseDto().build();

        when(curriculumVitaeService.isCurriculumVitaeExists(CV_UUID)).thenReturn(true);
        when(aboutService.update(CV_UUID, aboutRequestDto)).thenReturn(aboutResponseDto);

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.put(ABOUT_UUID_URL_TEMPLATE, CV_UUID)
                        .contentType(APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(aboutRequestDto))
                )
                .andDo(print())
                .andExpect(status().isCreated())
                .andReturn();

        String returnedContent = mvcResult.getResponse().getContentAsString();
        String expected = objectMapper.writeValueAsString(aboutRequestDto);

        assertEquals(expected, returnedContent);

    }


    @Test
    void shouldReturn200WhenSaveAbout() throws Exception {
        AboutRequestDto aboutRequestDto = createAboutRequestDto().build();
        AboutResponseDto aboutResponseDto = createAboutResponseDto().build();

        when(curriculumVitaeService.isCurriculumVitaeExists(CV_UUID)).thenReturn(true);
        when(aboutService.save(CV_UUID, aboutRequestDto)).thenReturn(aboutResponseDto);

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.post(ABOUT_UUID_URL_TEMPLATE, CV_UUID)
                        .contentType(APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(aboutRequestDto))
                )
                .andDo(print())
                .andExpect(status().isCreated())
                .andReturn();

        String returnedContent = mvcResult.getResponse().getContentAsString();
        String expected = objectMapper.writeValueAsString(aboutRequestDto);

        assertEquals(expected, returnedContent);

    }


}
