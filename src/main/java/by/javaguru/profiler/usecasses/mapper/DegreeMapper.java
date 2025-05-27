package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Degree;
import by.javaguru.profiler.usecasses.dto.DegreeRequestDto;
import by.javaguru.profiler.usecasses.dto.DegreeResponseDto;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        builder = @Builder(disableBuilder = true))
public interface DegreeMapper {
    List<DegreeResponseDto> toListDto(List<Degree> degrees);

    @Mapping(target = "id", ignore = true)
    Degree fromDtoToEntity(DegreeRequestDto dto);
    DegreeResponseDto fromEntityToDto(Degree entity);
}
