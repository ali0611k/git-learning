package by.javaguru.profiler.usecasses.dto;

import lombok.Builder;

@Builder(setterPrefix = "with")
public record CourseResponseDto(
        Integer sequenceNumber,
        PeriodCourseDto periodFrom,
        PeriodCourseDto periodTo,
        Boolean presentTime,
        String school,
        String courseName,
        String description,
        String certificateUrl
) {
}
