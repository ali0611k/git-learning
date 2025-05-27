package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.api.exception.BadRequestException;
import by.javaguru.profiler.persistence.repository.DegreeRepository;
import by.javaguru.profiler.usecasses.DegreeService;
import by.javaguru.profiler.usecasses.dto.DegreeRequestDto;
import by.javaguru.profiler.usecasses.dto.DegreeResponseDto;
import by.javaguru.profiler.usecasses.mapper.DegreeMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DegreeServiceImpl implements DegreeService {
    private final DegreeRepository degreeRepository;
    private final DegreeMapper degreeMapper;

    @Transactional(readOnly = true)
    @Override
    public List<DegreeResponseDto> getDegrees(){
        log.info("find all degrees");
        return degreeRepository.findAllByOrderByName().stream()
                .map(degreeMapper::fromEntityToDto)
                .toList();
    }

    @Transactional
    @Override
    public Long create(DegreeRequestDto dto){
        log.info("create new degree");
        if (degreeRepository.findByName(dto.name()).isPresent())
            throw new BadRequestException(String.format("The degree with name: %s is exist ", dto.name()));
        return degreeRepository.save(degreeMapper.fromDtoToEntity(dto)).getId();
    }

    @Override
    public boolean isDegreeExist(Long id) {
        return degreeRepository.existsById(id);
    }
}
