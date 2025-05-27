package by.javaguru.profiler.usecasses.dto;

import lombok.Builder;

@Builder(setterPrefix = "with")
public record DegreeResponseDto(
        Long id,
        String name
) {
}
