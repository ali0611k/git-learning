package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.persistence.model.Degree;
import by.javaguru.profiler.persistence.repository.DegreeRepository;
import by.javaguru.profiler.usecasses.dto.DegreeResponseDto;
import by.javaguru.profiler.usecasses.mapper.DegreeMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import static by.javaguru.profiler.util.DegreeTestData.createDegree;
import static by.javaguru.profiler.util.DegreeTestData.createDegreeResponseDto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DegreeServiceImplTest {
    @InjectMocks
    private DegreeServiceImpl degreeService;
    @Mock
    private DegreeMapper degreeMapper;
    @Mock
    private DegreeRepository degreeRepository;
    @Test
    void shouldReturnAllDegreesWhenInvokeGetDegrees() {
        Degree degree = createDegree().build();
        DegreeResponseDto degreeDto = createDegreeResponseDto().build();

        when(degreeRepository.findAllByOrderByName()).thenReturn(List.of(degree));
        when(degreeMapper.fromEntityToDto(degree)).thenReturn(degreeDto);

        List<DegreeResponseDto> degreeDtoResponse = degreeService.getDegrees();
        assertEquals(1, degreeDtoResponse.size());

    }

}
