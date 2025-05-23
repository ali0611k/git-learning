package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.api.exception.AboutNotFoundException;
import by.javaguru.profiler.persistence.model.About;
import by.javaguru.profiler.persistence.model.CurriculumVitae;
import by.javaguru.profiler.persistence.repository.CurriculumVitaeRepository;
import by.javaguru.profiler.usecasses.AboutService;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;
import by.javaguru.profiler.usecasses.mapper.AboutMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AboutServiceImpl implements AboutService {

    private final CurriculumVitaeRepository curriculumVitaeRepository;
    private final AboutMapper aboutMapper;

    @Override
    @Transactional
    public AboutResponseDto save(String cvUuid, AboutRequestDto aboutRequestDto) {
        CurriculumVitae curriculumVitae = curriculumVitaeRepository.findCurriculumVitaeByUuid(cvUuid);
        About about = aboutMapper.fromRequestDtoToEntity(aboutRequestDto);
        about.setId(curriculumVitae.getId());
        curriculumVitae.setAbout(about);
        return aboutMapper.fromEntityToResponseDto(about);

    }

    @Override
    @Transactional(readOnly = true)
    public AboutResponseDto get(String cvUuid) {
        CurriculumVitae curriculumVitae = curriculumVitaeRepository.findCurriculumVitaeByUuid(cvUuid);
        About about = curriculumVitae.getAbout();
        if (about == null) {
            throw new AboutNotFoundException(String.format("About for cv %s not found", cvUuid));
        }
        return aboutMapper.fromEntityToResponseDto(about);
    }

    @Override
    @Transactional
    public AboutResponseDto update(String cvUuid, AboutRequestDto aboutRequestDto) {

        CurriculumVitae curriculumVitae = curriculumVitaeRepository.findCurriculumVitaeByUuid(cvUuid);
        About about = curriculumVitae.getAbout();
        if (about == null) {
            throw new AboutNotFoundException(String.format("About for cv %s not found", cvUuid));
        }
        aboutMapper.updateEntityFromDto(aboutRequestDto, about);
        return aboutMapper.fromEntityToResponseDto(about);
    }

    @Override
    @Transactional
    public void delete(String cvUuid) {
        CurriculumVitae curriculumVitae = curriculumVitaeRepository.findCurriculumVitaeByUuid(cvUuid);
        curriculumVitae.setAbout(null);
    }


}
