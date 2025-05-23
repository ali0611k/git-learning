package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.MysqlSQLTestContainerExtension;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;
import by.javaguru.profiler.util.AboutTestData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlGroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(MysqlSQLTestContainerExtension.class)
public class AboutApiControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @SqlGroup({
            @Sql(scripts = {"classpath:testdata/add_about.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
            @Sql(scripts = {"classpath:testdata/clear_about.sql"}, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn201AndJsonAboutResponseDtoWhenGet() {

        ResponseEntity<AboutResponseDto> response = restTemplate.exchange(
                AboutTestData.ABOUT_UUID_URL_TEMPLATE,
                HttpMethod.GET,
                null,
                AboutResponseDto.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());

    }

    @SqlGroup({
            @Sql(scripts = {"classpath:testdata/add_about.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
            @Sql(scripts = {"classpath:testdata/clear_about.sql"}, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn204WhenDeleteAbout() {

        ResponseEntity<Void> response = restTemplate.exchange(
                AboutTestData.ABOUT_UUID_URL_TEMPLATE,
                HttpMethod.DELETE,
                null,
                Void.class);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());

    }

    @SqlGroup({
            @Sql(scripts = {"classpath:testdata/add_about.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
            @Sql(scripts = {"classpath:testdata/clear_about.sql"}, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn204AndJsonAboutResponseDtoWhenUpdateAbout() {
        AboutRequestDto aboutRequestDto = AboutTestData.createAboutRequestDto().build();
        HttpEntity<AboutRequestDto> request = new HttpEntity<>(aboutRequestDto);

        ResponseEntity<AboutResponseDto> response = restTemplate.exchange(
                AboutTestData.ABOUT_UUID_URL_TEMPLATE,
                HttpMethod.PUT,
                request,
                AboutResponseDto.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());

    }

    @SqlGroup({
            @Sql(scripts = {"classpath:testdata/add_cvs.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
            @Sql(scripts = {"classpath:testdata/clear_about.sql"}, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn201AndJsonAboutResponseDtoWhenSaveAbout() {
        AboutRequestDto aboutRequestDto = AboutTestData.createAboutRequestDto().build();
        HttpEntity<AboutRequestDto> request = new HttpEntity<>(aboutRequestDto);

        ResponseEntity<AboutResponseDto> response = restTemplate.exchange(
                AboutTestData.ABOUT_UUID_URL_TEMPLATE,
                HttpMethod.POST,
                request,
                AboutResponseDto.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());

    }


}
