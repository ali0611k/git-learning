package by.javaguru.profiler.usecasses.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder(setterPrefix = "with")
public record AboutRequestDto(
        @NotBlank
        @Size(min = 1, max = 450)
        String description,
        @NotBlank
        @Size(min = 1, max = 255)
        String selfPresentation
) {
}
