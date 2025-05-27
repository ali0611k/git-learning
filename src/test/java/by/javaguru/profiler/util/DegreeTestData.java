package by.javaguru.profiler.util;

import by.javaguru.profiler.persistence.model.Degree;
import by.javaguru.profiler.usecasses.dto.DegreeRequestDto;
import by.javaguru.profiler.usecasses.dto.DegreeResponseDto;

public class DegreeTestData {

    public static final String DEGREE_URL_TEMPLATE = "/api/v1/degrees";

    public DegreeTestData() {
    }

    public static Degree.DegreeBuilder createDegree(){
        return Degree.builder().
                withId(23L).
                withName("bakalavr");
    }
    public static DegreeResponseDto.DegreeResponseDtoBuilder createDegreeResponseDto(){
        return DegreeResponseDto.builder()
                .withId(23L)
                .withName("bakalavr");
    }
    public static DegreeRequestDto.DegreeRequestDtoBuilder createDegreeRequestDto(){
        return DegreeRequestDto.builder()
                .withName("bakalavr");
    }
}
