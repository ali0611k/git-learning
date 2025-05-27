package by.javaguru.profiler.usecasses.dto;

import lombok.Builder;

@Builder(setterPrefix = "with")
public record MainEducationResponseDto(
        Integer sequenceNumber,
        PeriodMEDto periodFrom,
        PeriodMEDto periodTo,
        Boolean presentTime,
        String institution,
        String faculty,
        String specialty,
        String degreeName
) {
}
