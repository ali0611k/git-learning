package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Degree;
import by.javaguru.profiler.persistence.model.MainEducation;
import by.javaguru.profiler.usecasses.dto.MainEducationRequestDto;
import by.javaguru.profiler.usecasses.dto.MainEducationResponseDto;
import by.javaguru.profiler.usecasses.dto.PeriodMEDto;
import org.mapstruct.*;
import java.time.Year;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        builder = @Builder(disableBuilder = true))
public interface MainEducationMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "degree", expression = "java(idToDegree(requestDto.degreeId()))")
    MainEducation fromDtoToEntity(MainEducationRequestDto requestDto);

    @Mapping(target = "degreeName", source = "degree.name")
    @Mapping(target = "periodFrom", source = "periodFrom", qualifiedByName = "yearToPeriodDto")
    @Mapping(target = "periodTo", source = "periodTo", qualifiedByName = "yearToPeriodDto")
    MainEducationResponseDto fromEntityToDto(MainEducation entity);

    @Named("yearToPeriodDto")
    default PeriodMEDto yearToPeriodDto(Year year) {
        return new PeriodMEDto(year);
    }

    default Degree idToDegree(Long degreeId) {
        return degreeId != null ? Degree.builder().withId(degreeId).build() : null;
    }


}
