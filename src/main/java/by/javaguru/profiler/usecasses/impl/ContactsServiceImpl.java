
package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.api.exception.ContactsNotFoundException;
import by.javaguru.profiler.persistence.model.Contacts;
import by.javaguru.profiler.persistence.model.CurriculumVitae;
import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.persistence.repository.ContactsRepository;
import by.javaguru.profiler.persistence.repository.CurriculumVitaeRepository;
import by.javaguru.profiler.persistence.repository.PhoneCodeRepository;
import by.javaguru.profiler.usecasses.ContactsService;
import by.javaguru.profiler.usecasses.CurriculumVitaeService;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import by.javaguru.profiler.usecasses.mapper.ContactsMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ContactsServiceImpl implements ContactsService {

    private final ContactsRepository contactsRepository;
    private final CurriculumVitaeRepository curriculumVitaeRepository;
    private final ContactsMapper contactsMapper;
    private final PhoneCodeRepository phoneCodeRepository;
    private final CurriculumVitaeService curriculumVitaeService;


    @Override
    @Transactional
    public ContactsResponseDto saveContactsByCvUuid(ContactsRequestDto contactsRequestDto, String cvUuid) {
        CurriculumVitae curriculumVitae = curriculumVitaeRepository.getReferenceByUuid(cvUuid);
        Contacts contacts = contactsMapper.fromDtoToEntity(contactsRequestDto);
        contacts.setCurriculumVitae(curriculumVitae);
        curriculumVitae.setContacts(contacts);
        return contactsMapper.fromEntityToDto(contacts);
    }

    @Override
    @Transactional(readOnly = true)
    public ContactsResponseDto getContactsByCvUuid(String cvUuid) {
        Contacts contacts = curriculumVitaeService.getContactsByCvUuid(cvUuid);
        if (contacts == null) {
            throw new ContactsNotFoundException("Not contacts saved before for CV_UUID: " + cvUuid);
        }
        return contactsMapper.fromEntityToDto(contacts);
    }

    @Override
    public void deleteContactsByCvUuid(String cvUuid) {
        CurriculumVitae curriculumVitae = curriculumVitaeRepository.getReferenceByUuid(cvUuid);
        Contacts contacts = curriculumVitae.getContacts();
        if (contacts != null) {
            curriculumVitae.setContacts(null);
            contactsRepository.delete(contacts);
        }
        new ResponseEntity<>("deleted",HttpStatus.OK);
    }

    @Override
    public ContactsResponseDto updateContactsByCvUuid(ContactsRequestDto contactsRequestDto, String cvUuid) {
        Contacts existingContacts = curriculumVitaeService.getContactsByCvUuid(cvUuid);
        if (existingContacts == null) {
            throw new ContactsNotFoundException("Not contacts saved before for CV_UUID: " + cvUuid);
        }
        PhoneCode phoneCode = phoneCodeRepository.getPhoneCodeById(contactsRequestDto.phoneCodeId());
        contactsMapper.updateEntityFromDto(contactsRequestDto, existingContacts, phoneCode);
        Contacts updatedContacts = contactsRepository.save(existingContacts);
        return contactsMapper.fromEntityToDto(updatedContacts);
    }


}

