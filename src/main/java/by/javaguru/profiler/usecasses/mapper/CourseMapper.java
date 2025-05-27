package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Course;
import by.javaguru.profiler.usecasses.dto.*;
import org.mapstruct.*;

import java.time.YearMonth;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        builder = @Builder(disableBuilder = true))
public interface CourseMapper {

    @Mapping(target = "id", ignore = true)
    Course fromDtoToEntity(CourseRequestDto requestDto);

    @Mapping(target = "periodFrom", source = "periodFrom", qualifiedByName = "yearMonthToPeriodDto")
    @Mapping(target = "periodTo", source = "periodTo", qualifiedByName = "yearMonthToPeriodDto")
    CourseResponseDto fromEntityToDto(Course entity);

    @Named("yearMonthToPeriodDto")
    default PeriodCourseDto yearMonthToPeriodDto(YearMonth value) {
        return new PeriodCourseDto(value);
    }

    @Named("objectToYearMonth")
    default YearMonth objectYearDtoToYear(Object value) {
        return (YearMonth)value;
    }
}



