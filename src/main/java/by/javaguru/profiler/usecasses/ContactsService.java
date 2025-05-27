package by.javaguru.profiler.usecasses;

import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;


public interface ContactsService {

    ContactsResponseDto saveContactsByCvUuid(ContactsRequestDto contactsRequestDto, String cvUuid);

    ContactsResponseDto getContactsByCvUuid(String cvUuid);

    void deleteContactsByCvUuid(String cvUuid);

    ContactsResponseDto updateContactsByCvUuid(ContactsRequestDto contactsRequestDto, String cvUuid);

}
