package by.javaguru.profiler.util;

import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.persistence.model.Recommendation;
import by.javaguru.profiler.usecasses.dto.RecommendationRequestDto;
import by.javaguru.profiler.usecasses.dto.RecommendationResponseDto;

import java.util.Collections;
import java.util.Map;

public class RecommendationTestData {
    public static final String CV_Recommendation_URL_TEMPLATE = String.format("/api/v1/cvs/%s/recommendations", RecommendationTestData.CV_UUID);

    public static final String CV_UUID = "0a5a28ca-e960-420c-af53-50e6f6e80bf2";

    private static final Long ID=1L;
    private static final String FULL_NAME= "Ivan Ivanov";
    private static final String COMPANY= "Meta";
    private static final String POSITION= "Middle";
    private static final Long PHONE_CODE_ID= 2L;
    private static final String PHONE_NUMBER="7999123567";
    private static final String EMAIL="ivan@mail.ru";
    private static final String LINKEDIN="https://linkedin.com/in/ivanivanov";
    private static final String TELEGRAM="@ivan_telegram";
    private static final String VIBER="80991234567";
    private static final String WHATSAPP="80991234567";
    private static final String RECOMMENDATIONS="Good job!";
    private static final Integer PHONE_CODE = 380;
    private static final Map<Long, Integer> PHONE_CODE_MAP = Collections.singletonMap(PHONE_CODE_ID, PHONE_CODE);

    private RecommendationTestData(){

    }

    public static RecommendationRequestDto.RecommendationRequestDtoBuilder createRecommendationRequestDto(){
        return RecommendationRequestDto.builder()
                .withFullName(FULL_NAME)
                .withCompany(COMPANY)
                .withPosition(POSITION)
                .withPhoneCodeId(PHONE_CODE_ID)
                .withPhoneNumber(PHONE_NUMBER)
                .withEmail(EMAIL)
                .withLinkedIn(LINKEDIN)
                .withTelegram(TELEGRAM)
                .withViber(VIBER)
                .withWhatsApp(WHATSAPP)
                .withRecommendations(RECOMMENDATIONS);
    }

    public static RecommendationRequestDto getValidRecommendationRequestDto(){
        return new RecommendationRequestDto(
                FULL_NAME,
                COMPANY,
                POSITION,
                PHONE_CODE_ID,
                PHONE_NUMBER,
                EMAIL,
                LINKEDIN,
                TELEGRAM,
                VIBER,
                WHATSAPP,
                RECOMMENDATIONS
        );
    }

    public static RecommendationResponseDto getRecommendationResponseDto(RecommendationRequestDto requestDto){
        return RecommendationResponseDto.builder()
                .withId(ID)
                .withFullName(requestDto.fullName())
                .withCompany(requestDto.company())
                .withPosition(requestDto.position())
                .withPhoneCodeId(PHONE_CODE_ID)
                .withPhoneCode(PHONE_CODE)
                .withPhoneNumber(requestDto.phoneNumber())
                .withEmail(requestDto.email())
                .withLinkedIn(requestDto.linkedIn())
                .withTelegram(requestDto.telegram())
                .withViber(requestDto.viber())
                .withWhatsApp(requestDto.whatsApp())
                .withRecommendations(requestDto.recommendations()).build();
    }

    public static Recommendation getRecommendation(RecommendationRequestDto requestDto){
        Recommendation recommendation = new Recommendation();
        recommendation.setId(ID);
        recommendation.setFullName(requestDto.fullName());
        recommendation.setCompany(requestDto.company());
        recommendation.setPosition(requestDto.position());
        recommendation.setPhoneCode(getPhoneCode());
        recommendation.setPhoneNumber(requestDto.phoneNumber());
        recommendation.setLinkedIn(requestDto.linkedIn());
        recommendation.setEmail(requestDto.email());
        recommendation.setViber(requestDto.viber());
        recommendation.setTelegram(requestDto.telegram());
        recommendation.setWhatsApp(requestDto.whatsApp());
        recommendation.setRecommendations(requestDto.recommendations());
        return recommendation;
    }

    public static PhoneCode getPhoneCode() {
        PhoneCode phoneCode = new PhoneCode();
        phoneCode.setId(PHONE_CODE_ID);
        phoneCode.setCode(PHONE_CODE_MAP.get(phoneCode.getId()));
        return phoneCode;
    }


    

}
