package by.javaguru.profiler.usecasses.mapper;



import by.javaguru.profiler.persistence.model.Degree;

import by.javaguru.profiler.usecasses.dto.DegreeRequestDto;
import by.javaguru.profiler.usecasses.dto.DegreeResponseDto;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.List;
import static by.javaguru.profiler.util.DegreeTestData.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DegreeMapperTest {
    private final DegreeMapper degreeMapper = Mappers.getMapper(DegreeMapper.class);
    @Test
    void shouldMapCorrectlyAllFieldWhenInvokeFromEntityToDto() {
        Degree degree = createDegree().build();
        DegreeResponseDto degreeResponseDto = createDegreeResponseDto().build();
        assertEquals(degree.getId(), degreeResponseDto.id());
        assertEquals(degree.getId(), degreeResponseDto.id());
    }

    @Test
    void shouldMapCorrectlyAllFieldWhenInvokeFromDtoToEntity(){
        Degree degree = createDegree().build();
        DegreeRequestDto degreeRequestDto = createDegreeRequestDto().build();
        assertEquals(degree.getName(), degreeRequestDto.name());
    }

    @Test
    void shouldMapCorrectlyAllFieldsWhenInvokeToListDto() {
        List<Degree> degrees = List.of(createDegree().withId(1L).withName("baki").build(),
                createDegree().withId(2L).withName("magi").build());
        List<DegreeResponseDto> degreeDtos = degreeMapper.toListDto(degrees);

        List<Long> degreeIds = degrees.stream().map(Degree::getId).toList();
        List<Long> degreeDtoIds = degreeDtos.stream().map(DegreeResponseDto::id).toList();
        List<String> degreeNames = degrees.stream().map(Degree::getName).toList();
        List<String> degreeDtoNames = degreeDtos.stream().map(DegreeResponseDto::name).toList();

        assertEquals(degreeIds, degreeDtoIds);
        assertEquals(degreeNames, degreeDtoNames);
    }

}
