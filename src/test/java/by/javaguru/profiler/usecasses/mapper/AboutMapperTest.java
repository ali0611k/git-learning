package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.About;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;
import by.javaguru.profiler.util.AboutTestData;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AboutMapperTest {

    private final AboutMapper mapper = Mappers.getMapper(AboutMapper.class);

    @Test
    void shouldMapCorrectlyAllFieldsFromDtoToEntity() {
        AboutRequestDto aboutRequestDto = AboutTestData.createAboutRequestDto().build();

        About about = mapper.fromRequestDtoToEntity(aboutRequestDto);

        assertEquals(aboutRequestDto.description(), about.getDescription());
        assertEquals(aboutRequestDto.selfPresentation(), about.getSelfPresentation());
    }

    @Test
    void shouldMapCorrectlyAllFieldsFromEntityToDto() {
        About about = AboutTestData.createAbout().build();

        AboutResponseDto aboutResponseDto = mapper.fromEntityToResponseDto(about);

        assertEquals(about.getDescription(), aboutResponseDto.description());
        assertEquals(about.getSelfPresentation(), aboutResponseDto.selfPresentation());
    }

    @Test
    void shouldUpdateEntityFromDto() {
        About about = About.builder()
                .withId(1L)
                .withDescription("entity")
                .withSelfPresentation("entity").build();

        AboutRequestDto aboutRequestDto = AboutTestData.createAboutRequestDto().build();

        mapper.updateEntityFromDto(aboutRequestDto, about);

        assertEquals(aboutRequestDto.description(), about.getDescription());
        assertEquals(aboutRequestDto.selfPresentation(), about.getSelfPresentation());

    }

}
