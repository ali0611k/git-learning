package by.javaguru.profiler.usecasses;

import by.javaguru.profiler.usecasses.dto.DegreeRequestDto;
import by.javaguru.profiler.usecasses.dto.DegreeResponseDto;

import java.util.List;

public interface DegreeService {
    List<DegreeResponseDto> getDegrees();
    Long create (DegreeRequestDto dto);
    boolean isDegreeExist(Long id);
}
