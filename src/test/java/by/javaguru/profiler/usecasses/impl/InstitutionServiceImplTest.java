package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.api.exception.InstitutionAlreadyExistsException;
import by.javaguru.profiler.api.exception.InstitutionNotFoundException;
import by.javaguru.profiler.persistence.model.Institution;
import by.javaguru.profiler.persistence.repository.InstitutionRepository;
import by.javaguru.profiler.usecasses.dto.InstitutionRequestDto;
import by.javaguru.profiler.usecasses.dto.InstitutionResponseDto;
import by.javaguru.profiler.usecasses.mapper.InstitutionMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static by.javaguru.profiler.util.InstitutionsTestData.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InstitutionServiceImplTest {

    @InjectMocks
    private InstitutionServiceImpl institutionService;

    @Mock
    private InstitutionRepository institutionRepository;

    @Mock
    private InstitutionMapper institutionMapper;

    @Test
    void shouldReturnNotEmptyInstitutionListWhenGettingInstitutions() {
        Institution institution = createInstitution().build();
        InstitutionResponseDto institutionResponseDto = createInstitutionResponseDto().build();
        int expectedListSize = 1;

        when(institutionMapper.fromEntityToDto(institution)).thenReturn(institutionResponseDto);
        when(institutionRepository.findAllByOrderByName()).thenReturn(List.of(institution));

        List<InstitutionResponseDto> actualResult = institutionService.getInstitutions();
        assertEquals(expectedListSize, actualResult.size());
    }

    @Test
    void shouldReturnInstitutionResponseDtoWhenInstitutionSaved() {
        InstitutionRequestDto requestDto = createInstitutionRequestDto().build();
        Institution institution = createInstitution().build();
        InstitutionResponseDto institutionResponseDto = createInstitutionResponseDto().build();

        when(institutionMapper.fromDtoToEntity(requestDto)).thenReturn(institution);
        when(institutionRepository.save(institution)).thenReturn(institution);
        when(institutionMapper.fromEntityToDto(institution)).thenReturn(institutionResponseDto);

        InstitutionResponseDto savedInstitution = institutionService.save(requestDto);
        assertEquals(requestDto.name(), savedInstitution.name());
    }

    @Test
    void shouldThrowInstitutionAlreadyExistsExceptionWhenNameExists() {
        InstitutionRequestDto requestDto = createInstitutionRequestDto().build();
        String institutionName = requestDto.name();

        when(institutionRepository.existsByNameIgnoreCase(institutionName)).thenReturn(true);

        InstitutionAlreadyExistsException exception = assertThrows(
                InstitutionAlreadyExistsException.class,
                () -> institutionService.save(requestDto)
        );

        assertEquals(String.format("Institution with name %s already exists", institutionName), exception.getMessage());
        verify(institutionRepository).existsByNameIgnoreCase(institutionName);
        verify(institutionRepository, never()).save(any(Institution.class));
    }

    @Test
    void shouldSuccessfullyDeleteInstitutionWhenIdExists() {

        Long institutionId = 1L;
        when(institutionRepository.existsById(institutionId)).thenReturn(true);

        institutionService.deleteById(institutionId);

        verify(institutionRepository).existsById(institutionId);
        verify(institutionRepository).deleteById(institutionId);
    }

    @Test
    void shouldThrowInstitutionNotFoundExceptionWhenDeletingNonExistentInstitution() {

        Long nonExistentId = 1L;
        when(institutionRepository.existsById(nonExistentId)).thenReturn(false);

        InstitutionNotFoundException exception = assertThrows(
                InstitutionNotFoundException.class,
                () -> institutionService.deleteById(nonExistentId)
        );

        assertEquals(String.format("Institution with id %s not found", nonExistentId), exception.getMessage());
        verify(institutionRepository).existsById(nonExistentId);
        verify(institutionRepository, never()).deleteById(any(Long.class));
    }
}