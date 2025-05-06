package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.MysqlSQLTestContainerExtension;
import by.javaguru.profiler.usecasses.dto.CountryDto;
import by.javaguru.profiler.util.CountryTestData;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(MysqlSQLTestContainerExtension.class)
class CountryApiControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturn200AndJsonContentTypeWhenGetListOfCountries() {
        ResponseEntity<String> responseEntity = restTemplate.exchange(
                CountryTestData.COUNTRIES_URL_TEMPLATE,
                HttpMethod.GET,
                null,
                String.class);

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
    }

    @Test
    void shouldReturnExpectedNumberOfCountriesWhenGetListOfCountries() throws JsonProcessingException {
        ResponseEntity<String> responseEntity = restTemplate.exchange(
                CountryTestData.COUNTRIES_URL_TEMPLATE,
                HttpMethod.GET,
                null,
                String.class);

        List<CountryDto> actualResponse = objectMapper.readValue(responseEntity.getBody(), new TypeReference<>() {
        });

        assertThat(actualResponse).hasSize(CountryTestData.NUMBER_OF_COUNTRIES_IN_DB);

    }
}
