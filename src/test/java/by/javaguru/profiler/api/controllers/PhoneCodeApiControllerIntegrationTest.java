package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.MysqlSQLTestContainerExtension;
import by.javaguru.profiler.usecasses.dto.PhoneCodeDto;
import by.javaguru.profiler.util.PhoneCodeTestData;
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
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(MysqlSQLTestContainerExtension.class)
class PhoneCodeApiControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturn200AndExpectedPhoneCodesResponseJson() throws JsonProcessingException {
        ResponseEntity<String> response = restTemplate.exchange(
                PhoneCodeTestData.PHONE_CODE_URL_TEMPLATE,
                HttpMethod.GET,
                null,
                String.class
        );

        List<PhoneCodeDto> actualResponse = objectMapper.readValue(response.getBody(), new TypeReference<>() {
        });
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertThat(actualResponse).hasSize(183);
    }
}
