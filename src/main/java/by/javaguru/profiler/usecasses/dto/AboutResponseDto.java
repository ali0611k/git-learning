package by.javaguru.profiler.usecasses.dto;

import lombok.Builder;

@Builder(setterPrefix = "with")
public record AboutResponseDto(
        String description,
        String selfPresentation
) {
}
