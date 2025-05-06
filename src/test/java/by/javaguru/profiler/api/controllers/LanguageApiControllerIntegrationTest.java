package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.MysqlSQLTestContainerExtension;
import by.javaguru.profiler.usecasses.dto.LanguageResponseDto;
import by.javaguru.profiler.util.LanguageTestData;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(MysqlSQLTestContainerExtension.class)
class LanguageApiControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturn200AndJsonContentTypeWhenGetListOfLanguages() {
        ResponseEntity<String> response = restTemplate.exchange(
                LanguageTestData.LANGUAGE_URL_TEMPLATE,
                HttpMethod.GET,
                null,
                String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, response.getHeaders().getContentType());
    }

    @Test
    void shouldReturnNotEmptyListWhenGetListOfLanguages() {
        ResponseEntity<List<LanguageResponseDto>> responseEntity = restTemplate.exchange(
                LanguageTestData.LANGUAGE_URL_TEMPLATE,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {
                }
        );

        List<LanguageResponseDto> languages = responseEntity.getBody();
        assertNotNull(languages);
    }

    @Test
    void shouldReturnExpectedLanguageResponseJson() throws JsonProcessingException {
        ResponseEntity<String> response = restTemplate.exchange(
                LanguageTestData.LANGUAGE_URL_TEMPLATE,
                HttpMethod.GET,
                null,
                String.class
        );

        List<LanguageResponseDto> actualResponse = objectMapper.readValue(response.getBody(), new TypeReference<>() {
        });
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertThat(actualResponse).hasSize(185);
    }
}

