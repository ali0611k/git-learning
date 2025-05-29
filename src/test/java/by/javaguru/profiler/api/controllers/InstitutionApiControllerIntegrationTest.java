package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.MysqlSQLTestContainerExtension;
import by.javaguru.profiler.api.exception.ErrorResponse;
import by.javaguru.profiler.usecasses.dto.InstitutionRequestDto;
import by.javaguru.profiler.usecasses.dto.InstitutionResponseDto;
import by.javaguru.profiler.util.InstitutionsTestData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlGroup;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(MysqlSQLTestContainerExtension.class)
class InstitutionApiControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    @SqlGroup({
            @Sql(scripts = "classpath:testdata/add_institutions_test_data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/clear_institutions_test_data.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)})
    void getAllShouldReturn200AndCorrectListOfInstitutions() {
        ResponseEntity<List<InstitutionResponseDto>> responseEntity = restTemplate.exchange(
                InstitutionsTestData.INSTITUTION_URL_TEMPLATE,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {}
        );

        List<InstitutionResponseDto> institutionResponseDtos = responseEntity.getBody();
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
        assertNotNull(institutionResponseDtos);
        assertEquals(4, institutionResponseDtos.size());
    }

    @Test
    @Sql(scripts = "classpath:testdata/clear_institutions_test_data.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void postShouldReturn201AndCreatedInstitution() {
            InstitutionRequestDto requestDto = InstitutionRequestDto.builder()
                    .withName("Novosibirsk State University").build();

        ResponseEntity<InstitutionResponseDto> responseEntity = restTemplate.exchange(
                    InstitutionsTestData.INSTITUTION_URL_TEMPLATE,
                    HttpMethod.POST,
                    new HttpEntity<>(requestDto),
                    InstitutionResponseDto.class);

        InstitutionResponseDto institutionResponseDto = responseEntity.getBody();

        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
        assertNotNull(institutionResponseDto);
        assertNotNull(institutionResponseDto.id());
        assertEquals(institutionResponseDto.name(), requestDto.name());
    }

    @Test
    @SqlGroup({
            @Sql(scripts = "classpath:testdata/add_institutions_test_data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/clear_institutions_test_data.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)})
    void postShouldReturn409ConflictWhenInstitutionAlreadyExists() {
        InstitutionRequestDto requestDto = InstitutionRequestDto.builder()
                .withName("Novosibirsk State University").build();

        ResponseEntity<ErrorResponse> responseEntity = restTemplate.exchange(
                InstitutionsTestData.INSTITUTION_URL_TEMPLATE,
                HttpMethod.POST,
                new HttpEntity<>(requestDto),
                ErrorResponse.class);

        ErrorResponse errorResponse = responseEntity.getBody();

        assertEquals(HttpStatus.CONFLICT, responseEntity.getStatusCode());
        assertNotNull(errorResponse);
        assertEquals(409, errorResponse.statusCode());
        assertTrue(errorResponse.message().contains("already exists"));
    }

    @Test
    void postShouldReturn400WhenRequestDtoInvalid() {
        InstitutionRequestDto requestDto = InstitutionRequestDto.builder()
                .withName(null).build();

        ResponseEntity<String> responseEntity = restTemplate.exchange(
                InstitutionsTestData.INSTITUTION_URL_TEMPLATE,
                HttpMethod.POST,
                new HttpEntity<>(requestDto),
                String.class
        );

        String errorResponse = responseEntity.getBody();

        assertEquals(HttpStatus.BAD_REQUEST, responseEntity.getStatusCode());
        assertNotNull(errorResponse);
        assertTrue(errorResponse.contains("Institution name must not be null"));
    }

    @Test
    @SqlGroup({
            @Sql(scripts = "classpath:testdata/add_institutions_test_data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/clear_institutions_test_data.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)})
    void deleteShouldReturn204() {

        ResponseEntity<Void> responseEntity = restTemplate.exchange(
                InstitutionsTestData.INSTITUTION_URL_TEMPLATE + "/999999",
                HttpMethod.DELETE,
                null,
                Void.class);

        assertEquals(HttpStatus.NO_CONTENT, responseEntity.getStatusCode());
    }

    @Test
    void deleteShouldReturn404WhenInstitutionDoesNotExist() {
        ResponseEntity<ErrorResponse> responseEntity = restTemplate.exchange(
                InstitutionsTestData.INSTITUTION_URL_TEMPLATE+ "/888888",
                HttpMethod.DELETE,
                null,
                ErrorResponse.class);

        ErrorResponse errorResponse = responseEntity.getBody();

        assertEquals(HttpStatus.NOT_FOUND, responseEntity.getStatusCode());
        assertNotNull(errorResponse);
        assertEquals(404, errorResponse.statusCode());
        assertTrue(errorResponse.message().contains("not found"));
    }

    @Test
    void deleteShouldReturn400WhenIdInvalid() {
        ResponseEntity<ErrorResponse> responseEntity = restTemplate.exchange(
                InstitutionsTestData.INSTITUTION_URL_TEMPLATE+ "/abc",
                HttpMethod.DELETE,
                null,
                ErrorResponse.class);

        ErrorResponse errorResponse = responseEntity.getBody();

        assertEquals(HttpStatus.BAD_REQUEST, responseEntity.getStatusCode());
        assertNotNull(errorResponse);
        assertEquals(400, errorResponse.statusCode());
        assertTrue(errorResponse.message().contains("should be of type"));
    }
}
