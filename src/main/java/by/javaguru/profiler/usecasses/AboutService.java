package by.javaguru.profiler.usecasses;

import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;

public interface AboutService {
    AboutResponseDto save(String cvUuid, AboutRequestDto about);
    AboutResponseDto get(String cvUuid);
    AboutResponseDto update(String cvUuid, AboutRequestDto about);
    void delete(String cvUuid);
}
