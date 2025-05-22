package by.javaguru.profiler.util;

import by.javaguru.profiler.usecasses.dto.CourseResponseDto;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

import static by.javaguru.profiler.util.PeriodCourseTestData.createPeriodCourse;

public class EducCourseTestData {

    private static final YearMonth DEFAULT_END_YEAR_MONTH = YearMonth.of(2020, 5);
    private static final YearMonth DEFAULT_START_YEAR_MONTH = YearMonth.of(2020, 1);
    private static final String DEFAULT_SCHOOL_NAME = "School Name";
    private static final String DEFAULT_COURSE_NAME = "Course Name";
    private static final String DEFAULT_DESCRIPTION = "Descriptive description";
    private static final String DEFAULT_CERTIFICATE_URL = "http://example.com/link";

    public static CourseResponseDto createEducCourseResponseDto(){

        return CourseResponseDto.builder()
                .withSequenceNumber(1)
                .withPeriodFrom(createPeriodCourse(DEFAULT_START_YEAR_MONTH))
                .withPeriodTo(createPeriodCourse(DEFAULT_END_YEAR_MONTH))
                .withPresentTime(false)
                .withSchool(DEFAULT_SCHOOL_NAME)
                .withCourseName(DEFAULT_COURSE_NAME)
                .withDescription(DEFAULT_DESCRIPTION)
                .withCertificateUrl(DEFAULT_CERTIFICATE_URL)
                .build();

    }

    public static List<CourseResponseDto> createEducCourseResponseDtoList(){

        List<CourseResponseDto> courseResponseDtoList = new ArrayList<>();

        courseResponseDtoList.add(
                CourseResponseDto.builder()
                        .withSequenceNumber(1)
                        .withPeriodFrom(createPeriodCourse(DEFAULT_END_YEAR_MONTH))
                        .withPeriodTo(createPeriodCourse(DEFAULT_START_YEAR_MONTH))
                        .withPresentTime(false)
                        .withSchool(DEFAULT_SCHOOL_NAME)
                        .withCourseName(DEFAULT_COURSE_NAME)
                        .withDescription(DEFAULT_DESCRIPTION)
                        .withCertificateUrl(DEFAULT_CERTIFICATE_URL)
                        .build()
        );

        courseResponseDtoList.add(
                CourseResponseDto.builder()
                        .withSequenceNumber(2)
                        .withPeriodFrom(createPeriodCourse(DEFAULT_END_YEAR_MONTH))
                        .withPeriodTo(createPeriodCourse(DEFAULT_START_YEAR_MONTH))
                        .withPresentTime(false)
                        .withSchool(DEFAULT_SCHOOL_NAME)
                        .withCourseName(DEFAULT_COURSE_NAME)
                        .withDescription(DEFAULT_DESCRIPTION)
                        .withCertificateUrl(DEFAULT_CERTIFICATE_URL)
                        .build()
        );

        courseResponseDtoList.add(
                CourseResponseDto.builder()
                        .withSequenceNumber(3)
                        .withPeriodFrom(createPeriodCourse(DEFAULT_END_YEAR_MONTH))
                        .withPeriodTo(createPeriodCourse(DEFAULT_START_YEAR_MONTH))
                        .withPresentTime(false)
                        .withSchool(DEFAULT_SCHOOL_NAME)
                        .withCourseName(DEFAULT_COURSE_NAME)
                        .withDescription(DEFAULT_DESCRIPTION)
                        .withCertificateUrl(DEFAULT_CERTIFICATE_URL)
                        .build()
        );

        return courseResponseDtoList;
    }
}
