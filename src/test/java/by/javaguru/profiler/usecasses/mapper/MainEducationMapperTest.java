package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.MainEducation;
import by.javaguru.profiler.usecasses.dto.MainEducationRequestDto;
import by.javaguru.profiler.usecasses.dto.MainEducationResponseDto;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static by.javaguru.profiler.util.EducMainEducationTestData.createEducMainEducationResponseDto;
import static by.javaguru.profiler.util.MainEducationTestData.createMainEducation;
import static by.javaguru.profiler.util.MainEducationTestData.createMainEducationRequestDto;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainEducationMapperTest {

    private final MainEducationMapper mainEducationMapper = Mappers.getMapper(MainEducationMapper.class);

    @Test
    void shouldMapCorrectlyAllFieldsWhenInvokeFromEntityToDto() {

        MainEducation mainEducationSource = createMainEducation()
                .build();

        MainEducationResponseDto mainEducationResult = mainEducationMapper.fromEntityToDto(mainEducationSource);

        MainEducationResponseDto expectedEducMainEducation = createEducMainEducationResponseDto();


        assertThat(mainEducationResult).isNotNull();
        assertThat(mainEducationResult.sequenceNumber()).isEqualTo(expectedEducMainEducation.sequenceNumber());
        assertThat(mainEducationResult.periodFrom().value()).isEqualTo(expectedEducMainEducation.periodFrom().value());
        assertThat(mainEducationResult.periodFrom().leap()).isEqualTo(expectedEducMainEducation.periodFrom().leap());
        assertThat(mainEducationResult.periodTo().value()).isEqualTo(expectedEducMainEducation.periodTo().value());
        assertThat(mainEducationResult.periodTo().leap()).isEqualTo(expectedEducMainEducation.periodTo().leap());
        assertThat(mainEducationResult.presentTime()).isEqualTo(expectedEducMainEducation.presentTime());
        assertThat(mainEducationResult.institution()).isEqualTo(expectedEducMainEducation.institution());
        assertThat(mainEducationResult.faculty()).isEqualTo(expectedEducMainEducation.faculty());
        assertThat(mainEducationResult.specialty()).isEqualTo(expectedEducMainEducation.specialty());
        assertThat(mainEducationResult.degreeName()).isEqualTo(expectedEducMainEducation.degreeName());

    }

    @Test
    void shouldMapCorrectlyAllFieldsWhenInvokeFromDtoToEntity() {
        MainEducationRequestDto requestDto = createMainEducationRequestDto().build();
        MainEducation entity = mainEducationMapper.fromDtoToEntity(requestDto);

        assertEquals(requestDto.sequenceNumber(), entity.getSequenceNumber());
        assertEquals(requestDto.periodFrom(), entity.getPeriodFrom());
        assertEquals(requestDto.periodTo(), entity.getPeriodTo());
        assertEquals(requestDto.presentTime(), entity.getPresentTime());
        assertEquals(requestDto.institution(), entity.getInstitution());
        assertEquals(requestDto.faculty(), entity.getFaculty());
        assertEquals(requestDto.specialty(), entity.getSpecialty());
        assertEquals(requestDto.degreeId(), entity.getDegree().getId());
    }
}
