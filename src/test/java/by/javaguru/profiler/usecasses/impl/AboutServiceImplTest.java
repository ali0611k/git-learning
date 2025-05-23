package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.persistence.model.About;
import by.javaguru.profiler.persistence.model.CurriculumVitae;
import by.javaguru.profiler.persistence.repository.CurriculumVitaeRepository;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;
import by.javaguru.profiler.usecasses.mapper.AboutMapper;
import by.javaguru.profiler.util.AboutTestData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static by.javaguru.profiler.util.CurriculumVitaeTestData.CV_UUID;
import static by.javaguru.profiler.util.CurriculumVitaeTestData.getValidCurriculumVitae;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AboutServiceImplTest {

    @Mock
    private CurriculumVitaeRepository curriculumVitaeRepository;

    @Mock
    private AboutMapper aboutMapper;

    @InjectMocks
    private AboutServiceImpl aboutServiceImpl;

    @Test
    void shouldReturnAboutResponseDtoWhenSave() {
        CurriculumVitae curriculumVitae = getValidCurriculumVitae();
        AboutRequestDto aboutRequestDto = AboutTestData.createAboutRequestDto().build();
        AboutResponseDto aboutResponseDto = AboutTestData.createAboutResponseDto().build();
        About about = AboutTestData.createAbout().build();

        when(curriculumVitaeRepository.findCurriculumVitaeByUuid(CV_UUID)).thenReturn(curriculumVitae);
        when(aboutMapper.fromRequestDtoToEntity(aboutRequestDto)).thenReturn(about);
        when(aboutMapper.fromEntityToResponseDto(about)).thenReturn(aboutResponseDto);

        AboutResponseDto save = aboutServiceImpl.save(CV_UUID, aboutRequestDto);

        assertEquals(curriculumVitae.getId(), about.getId());
        assertEquals(about, curriculumVitae.getAbout());
        assertEquals(aboutResponseDto, save);

        verify(aboutMapper).fromRequestDtoToEntity(aboutRequestDto);
        verify(aboutMapper).fromEntityToResponseDto(about);

    }

    @Test
    void shouldReturnAboutResponseDtoWhenUpdate() {
        CurriculumVitae curriculumVitae = getValidCurriculumVitae();
        About about = AboutTestData.createAbout().build();
        curriculumVitae.setAbout(about);

        AboutRequestDto aboutRequestDto = AboutTestData.createAboutRequestDto().build();
        AboutResponseDto aboutResponseDto = AboutTestData.createAboutResponseDto().build();

        when(curriculumVitaeRepository.findCurriculumVitaeByUuid(CV_UUID)).thenReturn(curriculumVitae);
        doNothing().when(aboutMapper).updateEntityFromDto(aboutRequestDto, about);
        when(aboutMapper.fromEntityToResponseDto(about)).thenReturn(aboutResponseDto);

        AboutResponseDto update = aboutServiceImpl.update(CV_UUID, aboutRequestDto);

        assertEquals(update, aboutResponseDto);
        verify(aboutMapper).updateEntityFromDto(aboutRequestDto, about);
    }

    @Test
    void shouldReturnNothingWhenDelete() {
        CurriculumVitae curriculumVitae = getValidCurriculumVitae();
        About about = AboutTestData.createAbout().build();
        curriculumVitae.setAbout(about);

        when(curriculumVitaeRepository.findCurriculumVitaeByUuid(CV_UUID)).thenReturn(curriculumVitae);

        aboutServiceImpl.delete(CV_UUID);

        assertNull(curriculumVitae.getAbout());

    }

    @Test
    void shouldReturnAboutResponseDtoWhenGet() {
        CurriculumVitae curriculumVitae = getValidCurriculumVitae();
        About about = AboutTestData.createAbout().build();
        curriculumVitae.setAbout(about);

        AboutResponseDto aboutResponseDto = AboutTestData.createAboutResponseDto().build();

        when(aboutMapper.fromEntityToResponseDto(about)).thenReturn(aboutResponseDto);
        when(curriculumVitaeRepository.findCurriculumVitaeByUuid(CV_UUID)).thenReturn(curriculumVitae);

        AboutResponseDto returned = aboutServiceImpl.get(CV_UUID);

        assertEquals(aboutResponseDto, returned);
    }

}
