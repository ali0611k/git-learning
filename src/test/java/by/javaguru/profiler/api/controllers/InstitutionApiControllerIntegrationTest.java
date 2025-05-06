package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.MysqlSQLTestContainerExtension;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(MysqlSQLTestContainerExtension.class)
class InstitutionApiControllerIntegrationTest {
    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    /*@Test
    void shouldReturn200AndJsonContentTypeWhenGetListOfInstitutions() {
        ResponseEntity<String> response = restTemplate.exchange(
                InstitutionsTestData.INSTITUTION_URL_TEMPLATE,
                HttpMethod.GET,
                getAuthHttpEntity(),
                String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, response.getHeaders().getContentType());
    }*/

   /* @Test
    void shouldReturnNotEmptyListWhenGetListOfInstitutions() {
        ResponseEntity<List<InstitutionResponseDto>> responseEntity = restTemplate.exchange(
                InstitutionsTestData.INSTITUTION_URL_TEMPLATE,
                HttpMethod.GET,
                getAuthHttpEntity(),
                new ParameterizedTypeReference<>() {}
        );

        List<InstitutionResponseDto> actualResponse = responseEntity.getBody();
        assertNotNull(actualResponse);
    }*/

    /*@Test
    void shouldReturnExpectedInstitutionResponseJson() throws JsonProcessingException {
        ResponseEntity<String> response = restTemplate.exchange(
                InstitutionsTestData.INSTITUTION_URL_TEMPLATE,
                HttpMethod.GET,
                getAuthHttpEntity(),
                String.class
        );

        List<InstitutionResponseDto> actualResponse = objectMapper.readValue(response.getBody(), new TypeReference<>() {});
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertThat(actualResponse).hasSize(92);
    }*/

   /* @Test
    void shouldReturn200AndJsonContentTypeWhenPostInstitution() {
        ResponseEntity<String> response = restTemplate.exchange(
                InstitutionsTestData.INSTITUTION_URL_TEMPLATE,
                HttpMethod.POST,
                getAuthHttpEntity(),
                String.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, response.getHeaders().getContentType());
    }*/
}
