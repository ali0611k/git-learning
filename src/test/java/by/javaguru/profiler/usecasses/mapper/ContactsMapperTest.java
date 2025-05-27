package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Contacts;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import org.mapstruct.factory.Mappers;
import org.junit.jupiter.api.Test;

import static by.javaguru.profiler.util.ContactsTestData.createContacts;
import static by.javaguru.profiler.util.ContactsTestData.createContactsRequestDto;
import static org.junit.Assert.assertEquals;

class ContactsMapperTest {

    private final ContactsMapper contactsMapper = Mappers.getMapper(ContactsMapper.class);

    @Test
    void shouldMapCorrectlyAllFieldsWhenInvokeFromEntityToDto() {
        Contacts entity = createContacts().build();
        ContactsResponseDto responseDto = contactsMapper.fromEntityToDto(entity);

        assertEquals(entity.getPhoneCode().getId(), responseDto.phoneCodeId());
        assertEquals(entity.getPhoneCode().getCode(), responseDto.phoneCode());
        assertEquals(entity.getPhoneNumber(), responseDto.phoneNumber());
        assertEquals(entity.getEmail(), responseDto.email());
        assertEquals(entity.getSkype(), responseDto.skype());
        assertEquals(entity.getLinkedin(), responseDto.linkedin());
        assertEquals(entity.getPortfolio(), responseDto.portfolio());
    }

    @Test
    void shouldMapCorrectlyAllFieldsWhenInvokeFromDtoToEntity() {
        ContactsRequestDto requestDto = createContactsRequestDto().build();
        Contacts entity = contactsMapper.fromDtoToEntity(requestDto);

        assertEquals(requestDto.phoneCodeId(), entity.getPhoneCode().getId());
        assertEquals(requestDto.phoneNumber(), entity.getPhoneNumber());
        assertEquals(requestDto.email(), entity.getEmail());
        assertEquals(requestDto.skype(), entity.getSkype());
        assertEquals(requestDto.linkedin(), entity.getLinkedin());
        assertEquals(requestDto.portfolio(), entity.getPortfolio());
    }
}
