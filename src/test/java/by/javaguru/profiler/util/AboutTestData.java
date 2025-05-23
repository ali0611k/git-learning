package by.javaguru.profiler.util;

import by.javaguru.profiler.persistence.model.About;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;

public final class AboutTestData {

    public static final String USERNAME = "username";
    public static final String ABOUT_UUID_URL_TEMPLATE = String.format("/api/v1/cvs/%s/about", CurriculumVitaeTestData.CV_UUID);
    public static final String DESCRIPTION = "description";
    public static final String SELF_PRESENTATION = "selfPresentation";

    private AboutTestData() {}

    public static AboutRequestDto.AboutRequestDtoBuilder createAboutRequestDto() {

        return AboutRequestDto
                .builder()
                .withDescription(DESCRIPTION)
                .withSelfPresentation(SELF_PRESENTATION);
    }

    public static About.AboutBuilder createAbout() {
        return About.builder()
                .withId(1L)
                .withDescription(DESCRIPTION)
                .withSelfPresentation(SELF_PRESENTATION);
    }

    public static AboutResponseDto.AboutResponseDtoBuilder createAboutResponseDto() {

        return AboutResponseDto
                .builder()
                .withDescription(DESCRIPTION)
                .withSelfPresentation(SELF_PRESENTATION);
    }
}
