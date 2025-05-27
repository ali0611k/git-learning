package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.usecasses.ContactsService;
import by.javaguru.profiler.usecasses.CurriculumVitaeService;
import by.javaguru.profiler.usecasses.PhoneCodeService;
import by.javaguru.profiler.usecasses.annotation.IsCvExistsValidator;
import by.javaguru.profiler.usecasses.annotation.PhoneCodeValidator;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import by.javaguru.profiler.util.ContactsTestData;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static by.javaguru.profiler.util.ContactsTestData.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import jakarta.validation.ConstraintValidatorContext;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = ContactsApiController.class)
@ExtendWith(MockitoExtension.class)
class ContactsApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ContactsService contactsService;

    @MockBean
    private CurriculumVitaeService curriculumVitaeService;

    @MockBean
    private IsCvExistsValidator isCvExistsValidator;

    @MockBean
    private PhoneCodeService phoneCodeService;
    
    @MockBean
    private PhoneCodeValidator phoneCodeValidator;

    @Autowired
    private ObjectMapper objectMapper;

    private ContactsRequestDto contactsRequestDto;
    private ContactsResponseDto contactsResponseDto;

    @BeforeEach
    void setUp() {
        contactsRequestDto = createContactsRequestDto().build();
        contactsResponseDto = createContactsResponseDto().build();

        when(isCvExistsValidator.isValid(eq(ContactsTestData.CV_UUID), any(ConstraintValidatorContext.class))).thenReturn(true);
        when(phoneCodeValidator.isValid(anyLong(), any())).thenReturn(true);
        when(curriculumVitaeService.isCurriculumVitaeExists(ContactsTestData.CV_UUID)).thenReturn(true);
        when(phoneCodeService.isPhoneCodeExist(contactsRequestDto.phoneCodeId())).thenReturn(true);
    }

    @Test
    void getContactsById_ShouldReturnContactsResponseDto_WhenCvUuidExists() throws Exception {
        when(contactsService.getContactsByCvUuid(ContactsTestData.CV_UUID)).thenReturn(contactsResponseDto);

        mockMvc.perform(get(CONTACTS_URL_TEMPLATE)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value(contactsResponseDto.email()));

        verify(contactsService).getContactsByCvUuid(ContactsTestData.CV_UUID);
    }

    @Test
    void addContacts_ShouldReturnCreatedResponse_WhenValidDataProvided() throws Exception {
        when(contactsService.saveContactsByCvUuid(contactsRequestDto, ContactsTestData.CV_UUID)).thenReturn(contactsResponseDto);

        mockMvc.perform(post(CONTACTS_URL_TEMPLATE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(contactsRequestDto)))
                .andExpect(status().isCreated());

        verify(contactsService).saveContactsByCvUuid(contactsRequestDto, ContactsTestData.CV_UUID);
    }

    @Test
    void deleteContacts_ShouldReturnOk_WhenCvUuidExists() throws Exception {
        doNothing().when(contactsService).deleteContactsByCvUuid(ContactsTestData.CV_UUID);

        mockMvc.perform(delete(CONTACTS_URL_TEMPLATE)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());

        verify(contactsService).deleteContactsByCvUuid(ContactsTestData.CV_UUID);
    }

    @Test
    void updateContacts_ShouldReturnOkResponse_WhenValidDataProvided() throws Exception {
        when(contactsService.updateContactsByCvUuid(contactsRequestDto, ContactsTestData.CV_UUID)).thenReturn(contactsResponseDto);

        mockMvc.perform(put(CONTACTS_URL_TEMPLATE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(contactsRequestDto)))
                .andExpect(status().isOk());

        verify(contactsService).updateContactsByCvUuid(contactsRequestDto, ContactsTestData.CV_UUID);
    }
}
