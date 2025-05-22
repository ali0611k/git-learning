package by.javaguru.profiler.util;

import by.javaguru.profiler.usecasses.dto.PeriodCourseDto;
import java.time.YearMonth;

public class PeriodCourseTestData {

    public static PeriodCourseDto createPeriodCourse(YearMonth yearMonth){
        return new PeriodCourseDto(yearMonth);
    }
}
