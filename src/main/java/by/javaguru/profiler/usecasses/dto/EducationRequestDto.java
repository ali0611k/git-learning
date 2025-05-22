package by.javaguru.profiler.usecasses.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.util.List;

@Builder(setterPrefix = "with")
public record EducationRequestDto(
        @NotEmpty(message = "List of main educations must have at least 1 main education")
        @Size(max = 2, message = "Amount of main educations should not be more than 2")
        @Valid
        List<@NotNull(message = "Main educations must not be null") MainEducationRequestDto> mainEducations,

        @Size(max = 10, message = "Amount of courses should not be more than 10")
        List<CourseRequestDto> courses
) {
}
