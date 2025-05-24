package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.MysqlSQLTestContainerExtension;
import by.javaguru.profiler.usecasses.dto.RecommendationRequestDto;
import by.javaguru.profiler.usecasses.dto.RecommendationResponseDto;
import by.javaguru.profiler.util.RecommendationTestData;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlGroup;
import org.springframework.test.context.jdbc.SqlMergeMode;

import java.util.List;

import static by.javaguru.profiler.util.RecommendationTestData.CV_Recommendation_URL_TEMPLATE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SqlGroup({@Sql(scripts = "classpath:testdata/add_cvs.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(scripts = "classpath:testdata/clear_recommendations.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
})
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(MysqlSQLTestContainerExtension.class)
public class RecommendationApiControllerIntegrationTest {
    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @SqlMergeMode(SqlMergeMode.MergeMode.MERGE)
    @Sql(scripts = "classpath:testdata/add_recommendations.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    void shouldReturnExpectedPositionResponseJsonAnd200WhenGetListOfRecommendation() throws Exception {
        ResponseEntity<String> response = restTemplate.exchange(
                CV_Recommendation_URL_TEMPLATE,
                HttpMethod.GET,
                null,
                String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, response.getHeaders().getContentType());
    }

    @Test
    void shouldReturn201AndJsonContentTypeWhenAddSuccessful() {
        RecommendationRequestDto requestDto = RecommendationTestData.getValidRecommendationRequestDto();
        List<RecommendationRequestDto> requestDtoList = List.of(requestDto);
        HttpEntity<List<RecommendationRequestDto>> requestEntity = new HttpEntity<>(requestDtoList);

        ResponseEntity<String> responseEntity = restTemplate.exchange(
                CV_Recommendation_URL_TEMPLATE,
                HttpMethod.POST,
                requestEntity,
                String.class);

        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
    }

    @Test
    void shouldReturnExpectedResponseJsonWhenAddSuccessful() {
        RecommendationRequestDto requestDto = RecommendationTestData.getValidRecommendationRequestDto();
        List<RecommendationRequestDto> requestDtoList = List.of(requestDto);
        HttpEntity<List<RecommendationRequestDto>> requestEntity = new HttpEntity<>(requestDtoList);

        ResponseEntity<RecommendationResponseDto[]> responseEntity = restTemplate.exchange(
                CV_Recommendation_URL_TEMPLATE,
                HttpMethod.POST,
                requestEntity,
                RecommendationResponseDto[].class);
        RecommendationResponseDto[] actualResponse = responseEntity.getBody();
        assertNotNull(actualResponse);
        assertEquals(1, actualResponse.length);

        RecommendationResponseDto actual = actualResponse[0];
        assertEquals(requestDto.fullName(), actual.fullName());
        assertEquals(requestDto.recommendations(), actual.recommendations());
    }

    @SqlMergeMode(SqlMergeMode.MergeMode.MERGE)
    @Sql(scripts = "classpath:testdata/add_recommendations.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    void shouldReturn201WhenUpdateSuccessful() {
        RecommendationRequestDto requestDto = RecommendationTestData.getValidRecommendationRequestDto();
        List<RecommendationRequestDto> requestDtoList = List.of(requestDto);
        HttpEntity<List<RecommendationRequestDto>> requestEntity = new HttpEntity<>(requestDtoList);

        ResponseEntity<String> responseEntity = restTemplate.exchange(
                CV_Recommendation_URL_TEMPLATE,
                HttpMethod.PUT,
                requestEntity,
                String.class);

        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());

    }

    @SqlMergeMode(SqlMergeMode.MergeMode.MERGE)
    @Sql(scripts = "classpath:testdata/add_recommendations.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    void shouldReturnExpectedResponseJsonWhenUpdate() {
        RecommendationRequestDto requestDto = RecommendationTestData.getValidRecommendationRequestDto();
        List<RecommendationRequestDto> requestDtoList = List.of(requestDto);
        HttpEntity<List<RecommendationRequestDto>> requestEntity = new HttpEntity<>(requestDtoList);

        ResponseEntity<RecommendationResponseDto[]> responseEntity = restTemplate.exchange(
                CV_Recommendation_URL_TEMPLATE,
                HttpMethod.PUT,
                requestEntity,
                RecommendationResponseDto[].class);
        RecommendationResponseDto[] actualResponse = responseEntity.getBody();
        assertEquals(actualResponse[0].recommendations(), requestDto.recommendations());
        assertEquals(actualResponse[0].fullName(), requestDto.fullName());
    }

    @SqlMergeMode(SqlMergeMode.MergeMode.MERGE)
    @Sql(scripts = "classpath:testdata/add_recommendations.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    void shouldDeleteRecommendationsAndReturn200() {
        ResponseEntity<Void> response = restTemplate.exchange(
                CV_Recommendation_URL_TEMPLATE,
                HttpMethod.DELETE,
                null,
                Void.class
        );


        assertEquals(HttpStatus.OK, response.getStatusCode());
    }
}
