package by.javaguru.profiler.usecasses.impl;


import by.javaguru.profiler.api.exception.ContactsNotFoundException;
import by.javaguru.profiler.persistence.model.Contacts;
import by.javaguru.profiler.persistence.model.CurriculumVitae;
import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.persistence.repository.ContactsRepository;
import by.javaguru.profiler.persistence.repository.CurriculumVitaeRepository;
import by.javaguru.profiler.persistence.repository.PhoneCodeRepository;
import by.javaguru.profiler.usecasses.dto.*;
import by.javaguru.profiler.usecasses.mapper.ContactsMapper;
import by.javaguru.profiler.util.PhoneCodeTestData;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static by.javaguru.profiler.util.ContactsTestData.*;
import static by.javaguru.profiler.util.CurriculumVitaeTestData.CV_UUID;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ContactsServiceImplTest {

    @InjectMocks
    private ContactsServiceImpl contactsService;

    @Mock
    private ContactsRepository contactsRepository;

    @Mock
    private CurriculumVitaeRepository curriculumVitaeRepository;

    @Mock
    private ContactsMapper contactsMapper;

    @Mock
    private PhoneCodeRepository phoneCodeRepository;

    @Mock
    private CurriculumVitaeServiceImpl curriculumVitaeService;

    private Contacts savedEntity;
    private CurriculumVitae curriculumVitae;

    @BeforeEach
    void setUp() {
        savedEntity = createContacts().build();
        curriculumVitae = new CurriculumVitae();
        curriculumVitae.setUuid("test-cv-uuid");
        savedEntity.setCurriculumVitae(curriculumVitae);
        curriculumVitae.setContacts(savedEntity);
    }

    @Test
    void saveContactsByCvUuid_ShouldSaveContactsAndReturnResponseDto() {

        ContactsRequestDto requestDto = createContactsRequestDto().build();
        ContactsResponseDto responseDto = createContactsResponseDto().build();
        String cvUuid = "test-cv-uuid";

        when(curriculumVitaeRepository.getReferenceByUuid(cvUuid)).thenReturn(curriculumVitae);
        when(contactsMapper.fromDtoToEntity(requestDto)).thenReturn(savedEntity);
        when(contactsMapper.fromEntityToDto(savedEntity)).thenReturn(responseDto);

        ContactsResponseDto actualResponseDto = contactsService.saveContactsByCvUuid(requestDto, cvUuid);

        Assertions.assertNotNull(actualResponseDto);
        Assertions.assertEquals(responseDto, actualResponseDto);

        verify(curriculumVitaeRepository).getReferenceByUuid(cvUuid);
        verify(contactsMapper).fromDtoToEntity(requestDto);
        verify(contactsMapper).fromEntityToDto(savedEntity);
    }

    @Test
    void getContactsByCvUuid_Success() {
        ContactsResponseDto responseDto = createContactsResponseDto().build();
        when(curriculumVitaeService.getContactsByCvUuid(CV_UUID)).thenReturn(savedEntity);
        when(contactsMapper.fromEntityToDto(savedEntity)).thenReturn(responseDto);

        ContactsResponseDto result = contactsService.getContactsByCvUuid(CV_UUID);

        Assertions.assertNotNull(responseDto);
        Assertions.assertEquals(responseDto.phoneNumber(), result.phoneNumber());
        Assertions.assertEquals(responseDto.email(), result.email());

        verify(curriculumVitaeService, times(1)).getContactsByCvUuid(CV_UUID);
        verify(contactsMapper, times(1)).fromEntityToDto(savedEntity);

        verify(curriculumVitaeService).getContactsByCvUuid(CV_UUID);
        verify(contactsMapper).fromEntityToDto(savedEntity);
    }

    @Test
    void getContactsByCvUuid_ThrowsExceptionWhenNoContactsFound() {
        when(curriculumVitaeService.getContactsByCvUuid("non-existent-cv-uuid")).thenReturn(null);

        assertThrows(ContactsNotFoundException.class,
                () -> contactsService.getContactsByCvUuid("non-existent-cv-uuid"));

        verify(curriculumVitaeService, times(1))
                .getContactsByCvUuid("non-existent-cv-uuid");
        verify(contactsMapper, never()).fromEntityToDto(any());
    }

    @Test
    void deleteContactsByCvUuid_ShouldDeleteContacts_WhenCvUuidExists() {
        String cvUuid = "test-cv-uuid";
        when(curriculumVitaeRepository.getReferenceByUuid(cvUuid)).thenReturn(curriculumVitae);

        contactsService.deleteContactsByCvUuid(cvUuid);

        verify(curriculumVitaeRepository).getReferenceByUuid(cvUuid);
        verify(contactsRepository).delete(savedEntity);
        Assertions.assertNull(curriculumVitae.getContacts());
    }


    @Test
    void updateContactsByCvUuid_ShouldUpdateAndReturnContactsResponseDto() {
        String cvUuid = "test-cv-uuid";
        PhoneCode phoneCode = PhoneCodeTestData.createPhoneCode();
        ContactsRequestDto requestDto = createContactsRequestDto().build();
        ContactsResponseDto responseDto = createContactsResponseDto().build();
        when(curriculumVitaeService.getContactsByCvUuid(cvUuid)).thenReturn(savedEntity);
        when(phoneCodeRepository.getPhoneCodeById(requestDto.phoneCodeId())).thenReturn(phoneCode);
        when(contactsRepository.save(savedEntity)).thenReturn(savedEntity);
        when(contactsMapper.fromEntityToDto(savedEntity)).thenReturn(responseDto);

        ContactsResponseDto actualResponseDto = contactsService.updateContactsByCvUuid(requestDto, cvUuid);

        Assertions.assertNotNull(actualResponseDto);
        Assertions.assertEquals(responseDto, actualResponseDto);

        verify(curriculumVitaeService).getContactsByCvUuid(cvUuid);
        verify(phoneCodeRepository).getPhoneCodeById(requestDto.phoneCodeId());
        verify(contactsMapper).updateEntityFromDto(requestDto, savedEntity, phoneCode);
        verify(contactsRepository).save(savedEntity);
        verify(contactsMapper).fromEntityToDto(savedEntity);
    }

    @Test
    void updateContactsByCvUuid_ShouldThrowException_WhenContactsNotFound() {
        String cvUuid = "test-cv-uuid";
        ContactsRequestDto requestDto = createContactsRequestDto().build();
        when(curriculumVitaeService.getContactsByCvUuid(cvUuid)).thenReturn(null);

        ContactsNotFoundException exception = assertThrows(ContactsNotFoundException.class, () -> {
            contactsService.updateContactsByCvUuid(requestDto, cvUuid);
        });

        Assertions.assertEquals("Not contacts saved before for CV_UUID: " + cvUuid, exception.getMessage());

        verify(curriculumVitaeService).getContactsByCvUuid(cvUuid);
    }


}
