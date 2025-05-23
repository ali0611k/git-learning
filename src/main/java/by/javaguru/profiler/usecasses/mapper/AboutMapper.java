package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.About;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        builder = @Builder(disableBuilder = true))
public interface AboutMapper {

    @Mapping(target = "id", ignore = true)
    About fromRequestDtoToEntity(AboutRequestDto aboutRequestDto);

    AboutResponseDto fromEntityToResponseDto(About about);

    void updateEntityFromDto(AboutRequestDto dto, @MappingTarget About entity);
}
