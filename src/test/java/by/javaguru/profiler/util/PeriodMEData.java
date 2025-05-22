package by.javaguru.profiler.util;

import by.javaguru.profiler.usecasses.dto.PeriodMEDto;

import java.time.Year;

public class PeriodMEData {

    public static PeriodMEDto createPeriodMe(Year year){
        return new PeriodMEDto(year);
    }
}
