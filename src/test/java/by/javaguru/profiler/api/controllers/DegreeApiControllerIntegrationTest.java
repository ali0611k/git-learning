package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.MysqlSQLTestContainerExtension;
import by.javaguru.profiler.persistence.repository.DegreeRepository;
import by.javaguru.profiler.usecasses.dto.DegreeRequestDto;
import by.javaguru.profiler.usecasses.dto.DegreeResponseDto;

import com.fasterxml.jackson.core.type.TypeReference;

import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.junit.jupiter.api.Test;
import by.javaguru.profiler.util.DegreeTestData;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(MysqlSQLTestContainerExtension.class)
public class DegreeApiControllerIntegrationTest {
    @Autowired
    private TestRestTemplate restTemplate;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private DegreeRepository degreeRepository;

    @Test
    void shouldReturn200AndJsonContentTypeWhenGetListOfDegrees() {
        ResponseEntity<String> response = restTemplate.exchange(
                DegreeTestData.DEGREE_URL_TEMPLATE,
                HttpMethod.GET,
                null,
                String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, response.getHeaders().getContentType());
    }
    @Test
    void shouldReturnNotEmptyListWhenGetListOfDegrees() {
        ResponseEntity<List<DegreeResponseDto>> responseEntity = restTemplate.exchange(
                DegreeTestData.DEGREE_URL_TEMPLATE,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {}
        );
        List<DegreeResponseDto> actualResponse = responseEntity.getBody();
        assertNotNull(actualResponse);

        long expectedSize = degreeRepository.count();
        assertEquals(expectedSize, actualResponse.size(), "Sizes don't match");
    }
    @Test
    void shouldReturn201AndJsonContentTypeWhenPostDegrees() throws IOException {

        DegreeRequestDto requestDto = DegreeTestData.createDegreeRequestDto().build();
        HttpEntity<DegreeRequestDto> requestEntity = new HttpEntity<>(requestDto);

        ResponseEntity<String> response = restTemplate.exchange(
                DegreeTestData.DEGREE_URL_TEMPLATE,
                HttpMethod.POST,
                requestEntity,
                String.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, response.getHeaders().getContentType());
        Long  idResponseDto = objectMapper.readValue(response.getBody(), new TypeReference<>() {
        });
        degreeRepository.deleteById(idResponseDto);
    }

}

