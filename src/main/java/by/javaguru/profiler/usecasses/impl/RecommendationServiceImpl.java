package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.persistence.model.CurriculumVitae;
import by.javaguru.profiler.persistence.model.Recommendation;
import by.javaguru.profiler.persistence.repository.CurriculumVitaeRepository;
import by.javaguru.profiler.usecasses.RecommendationService;
import by.javaguru.profiler.usecasses.dto.RecommendationRequestDto;
import by.javaguru.profiler.usecasses.dto.RecommendationResponseDto;
import by.javaguru.profiler.usecasses.mapper.RecommendationMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RecommendationServiceImpl implements RecommendationService {

    private final CurriculumVitaeRepository curriculumVitaeRepository;
    private final RecommendationMapper mapper;


    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "RecommendationService::getByCvUuid",key = "#id")
    public List<RecommendationResponseDto> getByCvUuid(String uuid) {
        List<Recommendation> recommendations = curriculumVitaeRepository.findAllRecommendationsByCvUuid(uuid);
        log.debug("Found {} recommendations for CV with UUID: {}", recommendations.size(), uuid);
        return recommendations.stream().map(mapper::fromEntityToDto).toList();
    }

    @Override
    @Transactional
    public List<RecommendationResponseDto> add(String uuid, List<RecommendationRequestDto> dto) {
        CurriculumVitae curriculumVitae = curriculumVitaeRepository.getReferenceByUuid(uuid);
        List<Recommendation> curriculumVitaeRecommendations = curriculumVitae.getRecommendations();
        log.debug("CV with UUID {} currently has {} recommendations", uuid, curriculumVitaeRecommendations.size());
        curriculumVitaeRecommendations.addAll(dto.stream().map(mapper::fromDtoToEntity).toList());
        log.debug("Total recommendations after adding: {}", curriculumVitaeRecommendations.size());
        CurriculumVitae savedCv = curriculumVitaeRepository.save(curriculumVitae);
        return savedCv.getRecommendations().stream().map(mapper::fromEntityToDto).toList();
    }


    @Override
    @Transactional
    public List<RecommendationResponseDto> update(String uuid, List<RecommendationRequestDto> dto) {
        CurriculumVitae cV = curriculumVitaeRepository.getReferenceByUuid(uuid);
        List<Recommendation> recommendations = cV.getRecommendations();
        log.info("getting {} recommendations from DB ", recommendations.size());
        recommendations.clear();
        recommendations.addAll(dto.stream().map(mapper::fromDtoToEntity).toList());
        CurriculumVitae savedCv = curriculumVitaeRepository.save(cV);
        return savedCv.getRecommendations().stream().map(mapper::fromEntityToDto).toList();
    }

    @Override
    @Transactional
    public void deleteByCvUuid(String uuid) {
        CurriculumVitae cV = curriculumVitaeRepository.getReferenceByUuid(uuid);
        List<Recommendation> recommendations = cV.getRecommendations();
        log.debug("getting {} recommendations from DB ", recommendations.size());
        recommendations.clear();
        curriculumVitaeRepository.save(cV);
    }

}
