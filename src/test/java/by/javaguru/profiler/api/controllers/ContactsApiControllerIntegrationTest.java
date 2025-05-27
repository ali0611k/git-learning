package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.MysqlSQLTestContainerExtension;
import by.javaguru.profiler.usecasses.ContactsService;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import by.javaguru.profiler.util.ContactsTestData;
import by.javaguru.profiler.util.CurriculumVitaeTestData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.context.jdbc.Sql;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(MysqlSQLTestContainerExtension.class)
class ContactsApiControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ContactsService contactsService;

    private String cvUuid;
    private String url;
    private ContactsRequestDto requestDto;
    private ContactsResponseDto expectedResponseDto;

    @BeforeEach
    void setUp() {
        requestDto = ContactsTestData.createContactsRequestDto().build();
        expectedResponseDto = ContactsTestData.createContactsResponseDto().build();
        cvUuid = CurriculumVitaeTestData.CV_UUID;
        url = String.format("/api/v1/cvs/%s/contact", cvUuid);
    }

    @Test
    @Sql(scripts = "classpath:testdata/add_contacts.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:testdata/clear_contacts_test_data.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void getContactsById_ShouldReturnContactsResponseDto_WhenCvUuidExists() {
        ResponseEntity<ContactsResponseDto> responseEntity = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                ContactsResponseDto.class
        );

        assertNotNull(responseEntity);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());

        ContactsResponseDto actualResponseDto = responseEntity.getBody();
        assertNotNull(actualResponseDto);
        assertEquals(expectedResponseDto.portfolio(), actualResponseDto.portfolio());

        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());

    }

    @Test
    @Sql(scripts = "classpath:testdata/add_contacts.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:testdata/clear_contacts_test_data.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void deleteContacts_ShouldReturnOk_WhenCvUuidExists() {
        ResponseEntity<Void> responseEntity = restTemplate.exchange(
                url,
                HttpMethod.DELETE,
                null,
                Void.class
        );

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }

    @Test
    @Sql(scripts = "classpath:testdata/add_images_test_data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:testdata/add_cvs.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:testdata/clear_contacts_test_data.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void addContacts_ShouldReturnCreatedResponse_WhenValidDataProvided() {
        ResponseEntity<ContactsResponseDto> responseEntity = restTemplate.postForEntity(
                url,
                requestDto,
                ContactsResponseDto.class
        );

        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
        assertEquals(expectedResponseDto.portfolio(), responseEntity.getBody().portfolio());

    }

    @Test
    void addContacts_ShouldReturnBadRequest_WhenInvalidDataProvided() {
        ContactsRequestDto invalidRequestDto = ContactsTestData.createContactsRequestDto()
                .withEmail(null)
                .build();

        ResponseEntity<String> responseEntity = restTemplate.postForEntity(
                url,
                invalidRequestDto,
                String.class
        );

        assertEquals(HttpStatus.BAD_REQUEST, responseEntity.getStatusCode());

    }

    @Test
    @Sql(scripts = "classpath:testdata/add_contacts.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:testdata/clear_contacts_test_data.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void updateContacts_ShouldReturnOkResponse_WhenValidDataProvided() {
        ResponseEntity<ContactsResponseDto> responseEntity = restTemplate.exchange(
                url,
                HttpMethod.PUT,
                new HttpEntity<>(requestDto),
                ContactsResponseDto.class
        );

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(expectedResponseDto.portfolio(), responseEntity.getBody().portfolio());

    }

}