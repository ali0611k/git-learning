package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.persistence.model.Course;
import by.javaguru.profiler.persistence.model.MainEducation;
import by.javaguru.profiler.usecasses.CurriculumVitaeService;
import by.javaguru.profiler.usecasses.EducationService;
import by.javaguru.profiler.usecasses.dto.*;
import by.javaguru.profiler.usecasses.mapper.CourseMapper;
import by.javaguru.profiler.usecasses.mapper.EducationMapper;
import by.javaguru.profiler.usecasses.mapper.MainEducationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EducationServiceImpl implements EducationService {

    private final CurriculumVitaeService curriculumVitaeService;
    private final MainEducationMapper mainEducationMapper;
    private final CourseMapper courseMapper;
    private final EducationMapper educationMapper;


    @Transactional
    public EducationResponseDto save(EducationRequestDto educationRequestDto, String cvUuid) {

        List<MainEducationRequestDto> mainEducations = educationRequestDto.mainEducations();

        List<MainEducation> cvMainEducations = mainEducations.stream()
                .map(mainEducationMapper::fromDtoToEntity)
                .toList();

        curriculumVitaeService.saveMainEducationsToCv(cvUuid, cvMainEducations);

        List<CourseRequestDto> courses = educationRequestDto.courses();

        List<Course> cvCourses = courses.stream()
                .map(courseMapper::fromDtoToEntity)
                .toList();
        curriculumVitaeService.saveCoursesToCv(cvUuid, cvCourses);
        return educationMapper.fromEntitiesToDto(cvMainEducations, cvCourses);

    }

    @Override
    @Transactional(readOnly = true)
    public EducationResponseDto getEducationByCvUuid(String cvUuid) {
        List<MainEducation> mainEducations = curriculumVitaeService.getMainEducationsByCvUuid(cvUuid);
        List<Course> courses = curriculumVitaeService.getCoursesByCvUuid(cvUuid);
        return educationMapper.fromEntitiesToDto(mainEducations, courses);
    }

}
