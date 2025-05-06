package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.MysqlSQLTestContainerExtension;
import by.javaguru.profiler.persistence.model.Skill;
import by.javaguru.profiler.persistence.repository.SkillRepository;
import by.javaguru.profiler.usecasses.dto.SkillResponseDto;
import by.javaguru.profiler.usecasses.mapper.SkillMapper;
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
import java.util.Optional;

import static by.javaguru.profiler.api.controllers.SkillApiControllerTest.SKILLS_URL_TEMPLATE;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(MysqlSQLTestContainerExtension.class)
class SkillApiControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private SkillMapper skillMapper;

    @Autowired
    private SkillRepository skillRepository;

    private final String SKILLS_URL_TEMPLATE_BY_POSITION = "/api/v1/skills?position_id=1";
    private final Integer EXPECTED_NUMBER_OF_SKILLS = 358;
    private final Integer EXPECTED_NUMBER_OF_SKILLS_BY_POSITION = 8;

    @Test
    void shouldReturnExpectedSkillResponseJsonAnd200WhenGetListOfSkills() throws Exception {
        ResponseEntity<String> response = restTemplate.exchange(
                SKILLS_URL_TEMPLATE,
                HttpMethod.GET,
                null,
                String.class);

        List<SkillResponseDto> result = objectMapper.readValue(response.getBody(), new TypeReference<>() {
        });
        Optional<Skill> skill = skillRepository.findById(1L);
        if (skill.isPresent()) {
            SkillResponseDto skillResponseDto = skillMapper.fromEntityToDto(skill.get());
            assertEquals(skillResponseDto.name(), result.get(0).name());
        }

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, response.getHeaders().getContentType());
        assertEquals(EXPECTED_NUMBER_OF_SKILLS, result.size());
    }

    @Test
    void shouldReturnExpectedSkillResponseJsonAnd200WhenGetListOfSkillsByValidFirstPosition() throws Exception {
        ResponseEntity<String> response = restTemplate.exchange(
                SKILLS_URL_TEMPLATE_BY_POSITION,
                HttpMethod.GET,
                null,
                String.class);

        List<SkillResponseDto> result = objectMapper.readValue(response.getBody(), new TypeReference<>() {
        });

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, response.getHeaders().getContentType());
        assertEquals(EXPECTED_NUMBER_OF_SKILLS_BY_POSITION, result.size());
    }
}
