package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.api.exception.InstitutionAlreadyExistsException;
import by.javaguru.profiler.api.exception.InstitutionNotFoundException;
import by.javaguru.profiler.persistence.model.Institution;
import by.javaguru.profiler.persistence.repository.InstitutionRepository;
import by.javaguru.profiler.usecasses.InstitutionService;
import by.javaguru.profiler.usecasses.dto.InstitutionRequestDto;
import by.javaguru.profiler.usecasses.dto.InstitutionResponseDto;
import by.javaguru.profiler.usecasses.mapper.InstitutionMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class InstitutionServiceImpl implements InstitutionService {

    private final InstitutionRepository institutionRepository;
    private final InstitutionMapper institutionMapper;

    @Override
    public List<InstitutionResponseDto> getInstitutions() {
        List<Institution> institutions = institutionRepository.findAllByOrderByName();

        return institutions.stream()
                .map(institutionMapper::fromEntityToDto)
                .toList();
    }

    @Override
    @Transactional
    public InstitutionResponseDto save(InstitutionRequestDto dto) {
        String name = dto.name();
        if (institutionRepository.existsByNameIgnoreCase(name)) {
            log.warn("Institution with name {} already exists", name);
            throw new InstitutionAlreadyExistsException(String.format("Institution with name %s already exists", name));
        }

        Institution savedInstitution = institutionRepository
                .save(institutionMapper
                        .fromDtoToEntity(dto));
        log.debug("Institution with name {} is successful saved", name);
        return institutionMapper.fromEntityToDto(savedInstitution);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!institutionRepository.existsById(id)) {
            log.warn("Institution with id {} not found", id);
            throw new InstitutionNotFoundException(String.format("Institution with id %s not found", id));
        }

        institutionRepository.deleteById(id);
        log.debug("Institution with id {} is successful deleted", id);
    }
}
