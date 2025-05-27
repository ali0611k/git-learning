package by.javaguru.profiler.util;

import by.javaguru.profiler.persistence.model.Contacts;
import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;


public final class ContactsTestData {

    public static final String CONTACTS_URL_TEMPLATE = String.format("/api/v1/cvs/%s/contact", ContactsTestData.CV_UUID);
    private static final String DEFAULT_PHONENUMBER = "291112233";
    public static final String CV_UUID = "0a5a28ca-e960-420c-af53-50e6f6e80bf2";
    private static final Integer DEFAULT_PHONECODE = 7;
    private static final PhoneCode DEFAULT_PHONECODE_OBJECT = PhoneCodeTestData.createPhoneCode();
    private static final String DEFAULT_EMAIL = "user@gmail.com";
    private static final String DEFAULT_SKYPE = "live:irina_18";
    private static final String DEFAULT_LINKEDIN = "https://www.linkedin.com/example";
    private static final String DEFAULT_PORTFOLIO = "https://www.example.com/";

    private ContactsTestData() {
    }

    public static Contacts.ContactsBuilder createContacts() {
        return Contacts.builder()
                .withId(1L)
                .withPhoneCode(DEFAULT_PHONECODE_OBJECT)
                .withPhoneNumber(DEFAULT_PHONENUMBER)
                .withEmail(DEFAULT_EMAIL)
                .withSkype(DEFAULT_SKYPE)
                .withLinkedin(DEFAULT_LINKEDIN)
                .withPortfolio(DEFAULT_PORTFOLIO);
    }

    public static ContactsResponseDto.ContactsResponseDtoBuilder createContactsResponseDto() {
        return ContactsResponseDto.builder()
                .withPhoneCodeId(1L)
                .withPhoneCode(DEFAULT_PHONECODE)
                .withPhoneNumber(DEFAULT_PHONENUMBER)
                .withEmail(DEFAULT_EMAIL)
                .withSkype(DEFAULT_SKYPE)
                .withLinkedin(DEFAULT_LINKEDIN)
                .withPortfolio(DEFAULT_PORTFOLIO);
    }

    public static ContactsRequestDto.ContactsRequestDtoBuilder createContactsRequestDto() {
        return ContactsRequestDto.builder()
                .withPhoneCodeId(1L)
                .withPhoneNumber(DEFAULT_PHONENUMBER)
                .withEmail(DEFAULT_EMAIL)
                .withSkype(DEFAULT_SKYPE)
                .withLinkedin(DEFAULT_LINKEDIN)
                .withPortfolio(DEFAULT_PORTFOLIO);
    }
}

