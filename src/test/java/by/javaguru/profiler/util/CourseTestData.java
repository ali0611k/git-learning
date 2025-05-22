package by.javaguru.profiler.util;

import by.javaguru.profiler.persistence.model.Course;
import by.javaguru.profiler.usecasses.dto.CourseRequestDto;
import by.javaguru.profiler.usecasses.dto.CourseResponseDto;
import by.javaguru.profiler.usecasses.dto.PeriodCourseDto;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public final class CourseTestData {
    private static final YearMonth DEFAULT_END_YEAR_MONTH = YearMonth.of(2020, 5);
    private static final YearMonth DEFAULT_START_YEAR_MONTH = YearMonth.of(2020, 1);

    private static final PeriodCourseDto RESPONSE_DEFAULT_END_YEAR_MONTH = new PeriodCourseDto(DEFAULT_END_YEAR_MONTH);

    private static final PeriodCourseDto RESPONSE_DEFAULT_START_YEAR_MONTH = new PeriodCourseDto(DEFAULT_START_YEAR_MONTH);

    private static final String DEFAULT_SCHOOL_NAME = "School Name";
    private static final String DEFAULT_COURSE_NAME = "Course Name";
    private static final String DEFAULT_DESCRIPTION = "Descriptive description";
    private static final String DEFAULT_CERTIFICATE_URL = "http://example.com/link";

    private CourseTestData() {
    }

    public static Course.CourseBuilder createCourse() {
        return Course.builder()
                .withId(1L)
                .withSequenceNumber(1)
                .withPeriodFrom(DEFAULT_START_YEAR_MONTH)
                .withPeriodTo(DEFAULT_END_YEAR_MONTH)
                .withPresentTime(false)
                .withSchool(DEFAULT_SCHOOL_NAME)
                .withCourseName(DEFAULT_COURSE_NAME)
                .withDescription(DEFAULT_DESCRIPTION)
                .withCertificateUrl(DEFAULT_CERTIFICATE_URL);
    }

    public static CourseResponseDto.CourseResponseDtoBuilder createCourseResponseDto() {
        return CourseResponseDto.builder()
                .withSequenceNumber(1)
                .withPeriodFrom(RESPONSE_DEFAULT_START_YEAR_MONTH)
                .withPeriodTo(RESPONSE_DEFAULT_END_YEAR_MONTH)
                .withPresentTime(false)
                .withSchool(DEFAULT_SCHOOL_NAME)
                .withCourseName(DEFAULT_COURSE_NAME)
                .withDescription(DEFAULT_DESCRIPTION)
                .withCertificateUrl(DEFAULT_CERTIFICATE_URL);
    }

    public static CourseRequestDto.CourseRequestDtoBuilder createCourseRequestDto() {
        return CourseRequestDto.builder()
                .withSequenceNumber(1)
                .withPeriodFrom(DEFAULT_START_YEAR_MONTH)
                .withPeriodTo(DEFAULT_END_YEAR_MONTH)
                .withPresentTime(false)
                .withSchool(DEFAULT_SCHOOL_NAME)
                .withCourseName(DEFAULT_COURSE_NAME)
                .withDescription(DEFAULT_DESCRIPTION)
                .withCertificateUrl(DEFAULT_CERTIFICATE_URL);
    }

    public static List<CourseRequestDto> createCourseRequestDtoList() {
        List<CourseRequestDto> courseRequestDtoList = new ArrayList<>();
        courseRequestDtoList.add(createCourseRequestDto()
                .build());

        courseRequestDtoList.add(createCourseRequestDto()
                .withSequenceNumber(2)
                .build());

        courseRequestDtoList.add(createCourseRequestDto()
                .withSequenceNumber(3)
                .build());
        return courseRequestDtoList;
    }
}
