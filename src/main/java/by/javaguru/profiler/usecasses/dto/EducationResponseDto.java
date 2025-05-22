package by.javaguru.profiler.usecasses.dto;

import lombok.Builder;

import java.util.List;

@Builder(setterPrefix = "with")
public record EducationResponseDto(
        List<MainEducationResponseDto> mainEducations,
        List<CourseResponseDto> courses
) {
}
