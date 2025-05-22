package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Course;
import by.javaguru.profiler.usecasses.dto.CourseRequestDto;
import by.javaguru.profiler.usecasses.dto.CourseResponseDto;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static by.javaguru.profiler.util.CourseTestData.createCourse;
import static by.javaguru.profiler.util.CourseTestData.createCourseRequestDto;
import static by.javaguru.profiler.util.EducCourseTestData.createEducCourseResponseDto;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CourseMapperTest {

    private final CourseMapper courseMapper = Mappers.getMapper(CourseMapper.class);

    @Test
    void shouldMapCorrectlyAllFieldsWhenInvokeFromEntityToDto() {

        Course courseSource = createCourse().build();

        CourseResponseDto courseResult = courseMapper.fromEntityToDto(courseSource);

        CourseResponseDto expectedEducCourse = createEducCourseResponseDto();

        assertThat(courseResult.sequenceNumber()).isEqualTo(expectedEducCourse.sequenceNumber());
        assertThat(courseResult.periodFrom().year()).isEqualTo(expectedEducCourse.periodFrom().year());
        assertThat(courseResult.periodFrom().month()).isEqualTo(expectedEducCourse.periodFrom().month());
        assertThat(courseResult.periodFrom().monthValue()).isEqualTo(expectedEducCourse.periodFrom().monthValue());
        assertThat(courseResult.periodFrom().leap()).isEqualTo(expectedEducCourse.periodFrom().leap());
        assertThat(courseResult.periodTo().year()).isEqualTo(expectedEducCourse.periodTo().year());
        assertThat(courseResult.periodTo().month()).isEqualTo(expectedEducCourse.periodTo().month());
        assertThat(courseResult.periodTo().monthValue()).isEqualTo(expectedEducCourse.periodTo().monthValue());
        assertThat(courseResult.periodTo().leap()).isEqualTo(expectedEducCourse.periodTo().leap());
        assertThat(courseResult.presentTime()).isEqualTo(expectedEducCourse.presentTime());
        assertThat(courseResult.school()).isEqualTo(expectedEducCourse.school());
        assertThat(courseResult.courseName()).isEqualTo(expectedEducCourse.courseName());
        assertThat(courseResult.description()).isEqualTo(expectedEducCourse.description());
        assertThat(courseResult.certificateUrl()).isEqualTo(expectedEducCourse.certificateUrl());

    }

    @Test
    void shouldMapCorrectlyAllFieldsWhenInvokeFromDtoToEntity() {
        CourseRequestDto requestDto = createCourseRequestDto().build();
        Course entity = courseMapper.fromDtoToEntity(requestDto);

        assertEquals(requestDto.sequenceNumber(), entity.getSequenceNumber());
        assertEquals(requestDto.periodFrom(), entity.getPeriodFrom());
        assertEquals(requestDto.periodTo(), entity.getPeriodTo());
        assertEquals(requestDto.presentTime(), entity.getPresentTime());
        assertEquals(requestDto.school(), entity.getSchool());
        assertEquals(requestDto.courseName(), entity.getCourseName());
        assertEquals(requestDto.description(), entity.getDescription());
        assertEquals(requestDto.certificateUrl(), entity.getCertificateUrl());
    }
}
