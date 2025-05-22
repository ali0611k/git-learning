package by.javaguru.profiler.usecasses;

import by.javaguru.profiler.usecasses.dto.EducationRequestDto;
import by.javaguru.profiler.usecasses.dto.EducationResponseDto;

public interface EducationService {

    EducationResponseDto save(EducationRequestDto educationRequestDto, String cvUuid);

    EducationResponseDto getEducationByCvUuid(String cvUuid);

}
