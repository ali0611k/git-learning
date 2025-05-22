package by.javaguru.profiler.util;

import by.javaguru.profiler.usecasses.dto.MainEducationResponseDto;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

import static by.javaguru.profiler.util.PeriodMEData.createPeriodMe;

public class EducMainEducationTestData {
    private static final Year DEFAULT_END_YEAR = Year.of(2020);
    private static final Year DEFAULT_START_YEAR = Year.of(2015);
    private static final String DEFAULT_INSTITUTION_NAME = "Institution Name";
    private static final String DEFAULT_FACULTY_NAME = "Faculty Name";
    private static final String DEFAULT_SPECIALTY_NAME = "Specialty Name";


    public static MainEducationResponseDto createEducMainEducationResponseDto(){
        return MainEducationResponseDto.builder()
                .withSequenceNumber(1)
                .withPeriodFrom(createPeriodMe(DEFAULT_START_YEAR))
                .withPeriodTo(createPeriodMe(DEFAULT_END_YEAR))
                .withPresentTime(false)
                .withInstitution(DEFAULT_INSTITUTION_NAME)
                .withFaculty(DEFAULT_FACULTY_NAME)
                .withSpecialty(DEFAULT_SPECIALTY_NAME)
                .build();
    }

    public static List<MainEducationResponseDto> createEducMainEducationResponcetDtoList(){
        List<MainEducationResponseDto> mainEducationResponseDtoList = new ArrayList<>();
        mainEducationResponseDtoList.add(
                MainEducationResponseDto.builder()
                        .withSequenceNumber(1)
                        .withPeriodFrom(createPeriodMe(DEFAULT_START_YEAR))
                        .withPeriodTo(createPeriodMe(DEFAULT_END_YEAR))
                        .withPresentTime(false)
                        .withInstitution(DEFAULT_INSTITUTION_NAME)
                        .withFaculty(DEFAULT_FACULTY_NAME)
                        .withSpecialty(DEFAULT_SPECIALTY_NAME)
                        .build()
        );

        mainEducationResponseDtoList.add(
                MainEducationResponseDto.builder()
                        .withSequenceNumber(2)
                        .withPeriodFrom(createPeriodMe(DEFAULT_START_YEAR))
                        .withPeriodTo(createPeriodMe(DEFAULT_END_YEAR))
                        .withPresentTime(false)
                        .withInstitution(DEFAULT_INSTITUTION_NAME)
                        .withFaculty(DEFAULT_FACULTY_NAME)
                        .withSpecialty(DEFAULT_SPECIALTY_NAME)
                        .build()
        );

        return mainEducationResponseDtoList;

    }
}
