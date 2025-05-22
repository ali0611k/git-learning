package by.javaguru.profiler.usecasses.dto;

import java.time.Year;


public record PeriodMEDto(Year value, Boolean leap) {

    public PeriodMEDto(Year value) {
        this(value, value.isLeap());
    }
}

