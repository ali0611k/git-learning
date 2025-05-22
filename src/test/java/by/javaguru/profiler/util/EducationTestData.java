package by.javaguru.profiler.util;


import by.javaguru.profiler.usecasses.dto.EducationRequestDto;
import by.javaguru.profiler.usecasses.dto.EducationResponseDto;

import static by.javaguru.profiler.util.CourseTestData.createCourseRequestDtoList;
import static by.javaguru.profiler.util.EducCourseTestData.createEducCourseResponseDtoList;
import static by.javaguru.profiler.util.EducMainEducationTestData.createEducMainEducationResponcetDtoList;
import static by.javaguru.profiler.util.MainEducationTestData.createMainEducationRequestDtoList;


public final class EducationTestData {

    public static final String CV_EDUCATION_URL_TEMPLATE = String.format("/api/v1/cvs/%s/education", CurriculumVitaeTestData.CV_UUID);


    private EducationTestData() {
    }

    public static EducationRequestDto createEducationRequestDto() {
        return EducationRequestDto.builder()
                .withMainEducations(createMainEducationRequestDtoList())
                .withCourses(createCourseRequestDtoList())
                .build();
    }


    public static EducationResponseDto createEducationResponseDto(){
        return EducationResponseDto.builder()
                .withMainEducations(createEducMainEducationResponcetDtoList())
                .withCourses(createEducCourseResponseDtoList())
                .build();
    }

}
