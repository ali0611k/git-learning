package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Institution;
import by.javaguru.profiler.usecasses.dto.InstitutionRequestDto;
import by.javaguru.profiler.usecasses.dto.InstitutionResponseDto;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        builder = @Builder(disableBuilder = true))
public interface InstitutionMapper {

    InstitutionResponseDto fromEntityToDto(Institution institution);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", constant = "false")
    Institution fromDtoToEntity(InstitutionRequestDto dto);
}
