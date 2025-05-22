package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.persistence.model.Course;
import by.javaguru.profiler.persistence.model.MainEducation;
import by.javaguru.profiler.usecasses.dto.*;
import by.javaguru.profiler.usecasses.mapper.CourseMapper;
import by.javaguru.profiler.usecasses.mapper.EducationMapper;
import by.javaguru.profiler.usecasses.mapper.MainEducationMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static by.javaguru.profiler.util.CourseTestData.createCourse;
import static by.javaguru.profiler.util.CourseTestData.createCourseRequestDto;
import static by.javaguru.profiler.util.CurriculumVitaeTestData.CV_UUID;
import static by.javaguru.profiler.util.EducCourseTestData.createEducCourseResponseDto;
import static by.javaguru.profiler.util.EducMainEducationTestData.createEducMainEducationResponseDto;
import static by.javaguru.profiler.util.MainEducationTestData.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EducationServiceImplTest {

    @Mock
    private EducationMapper educationMapper;

    @Mock
    private MainEducationMapper mainEducationMapper;

    @Mock
    private CourseMapper courseMapper;

    @Mock
    private CurriculumVitaeServiceImpl curriculumVitaeService;

    @InjectMocks
    private EducationServiceImpl educationService;


    @Test
    void shouldReturnEducationResponseDtoWhenInvokeGetEducationByCvUuid() {

        List<MainEducation> mainEducationList = List.of(createMainEducation()
                .build());

        List<Course> courses = List.of(createCourse()
                .build());


        EducationResponseDto expectedEducationResponseDto = EducationResponseDto.builder()
                .withCourses(List.of(createEducCourseResponseDto()))
                .withMainEducations(List.of(createEducMainEducationResponseDto()))
                .build();

        when(curriculumVitaeService.getMainEducationsByCvUuid(CV_UUID)).thenReturn(mainEducationList);
        when(curriculumVitaeService.getCoursesByCvUuid(CV_UUID)).thenReturn(courses);
        when(educationMapper.fromEntitiesToDto(mainEducationList, courses)).thenReturn(expectedEducationResponseDto);

        EducationResponseDto educationResponseDtoResult = educationService.getEducationByCvUuid(CV_UUID);

        assertNotNull(educationResponseDtoResult);
        assertEquals(expectedEducationResponseDto, educationResponseDtoResult);

        verify(curriculumVitaeService, times(1)).getMainEducationsByCvUuid(CV_UUID);
        verify(curriculumVitaeService, times(1)).getCoursesByCvUuid(CV_UUID);
        verify(educationMapper, times(1)).fromEntitiesToDto(mainEducationList, courses);
    }


    @Test
    void shouldSaveEducationToCvWhenInvokeSave() {

        List<MainEducationRequestDto> mainEducationRequestDtoList = List.of(createMainEducationRequestDto().build());
        List<CourseRequestDto> courseRequestDtoList = List.of(createCourseRequestDto().build());

        EducationRequestDto educationRequestDto = EducationRequestDto.builder()
                .withMainEducations(mainEducationRequestDtoList)
                .withCourses(courseRequestDtoList)
                .build();


        List<MainEducation> mainEducationEntities = List.of(createMainEducation().build());
        List<Course> courseEntities = List.of(createCourse().build());

        EducationResponseDto expectedResponseDto = EducationResponseDto.builder()
                .withMainEducations(List.of(createEducMainEducationResponseDto()))
                .withCourses(List.of(createEducCourseResponseDto()))
                .build();

        when(mainEducationMapper.fromDtoToEntity(any()))
                .thenReturn(mainEducationEntities.get(0));
        when(courseMapper.fromDtoToEntity(any()))
                .thenReturn(courseEntities.get(0));

        when(educationMapper.fromEntitiesToDto(mainEducationEntities, courseEntities))
                .thenReturn(expectedResponseDto);

        EducationResponseDto actualResponseDto = educationService.save(educationRequestDto, CV_UUID);

        assertNotNull(actualResponseDto);
        assertEquals(expectedResponseDto, actualResponseDto);

        verify(mainEducationMapper, times(mainEducationRequestDtoList.size())).fromDtoToEntity(any());
        verify(courseMapper, times(courseRequestDtoList.size())).fromDtoToEntity(any());

        verify(curriculumVitaeService, times(1)).saveMainEducationsToCv(CV_UUID, mainEducationEntities);
        verify(curriculumVitaeService, times(1)).saveCoursesToCv(CV_UUID, courseEntities);
        verify(educationMapper, times(1)).fromEntitiesToDto(mainEducationEntities, courseEntities);
    }

}
