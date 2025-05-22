package by.javaguru.profiler.usecasses.dto;



import java.time.YearMonth;

public record PeriodCourseDto(int year, String month, int monthValue, Boolean leap) {

    public PeriodCourseDto(YearMonth value) {
        this(
                value.getYear(),
                value.getMonth().name(),
                value.getMonthValue(),
                value.isLeapYear()
        );
    }
}
