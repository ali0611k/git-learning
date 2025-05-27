package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.usecasses.ContactsService;
import by.javaguru.profiler.usecasses.annotation.IsCvExists;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import io.swagger.v3.oas.annotations.Operation;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Contacts Controller", description = "API for working with сontacts")
@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cvs/{uuid}/contact")
public class ContactsApiController {

    private final ContactsService contactsService;

    @Operation(summary = "Get Contacts from the user's cv")
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ContactsResponseDto> getContactsById(@PathVariable(name = "uuid")
                                                                   @IsCvExists String uuid) {
        return new ResponseEntity<>(contactsService.getContactsByCvUuid(uuid), HttpStatus.OK);
    }

    @Operation(summary = "Save Contacts in the user's cv")
    @PostMapping
    public ResponseEntity<ContactsResponseDto> addContacts(@RequestBody @Valid ContactsRequestDto request,
                                                           @PathVariable(name = "uuid") @IsCvExists String uuid) {
        log.debug("Input data for creating Contacts: {}", request);
        ContactsResponseDto response = contactsService.saveContactsByCvUuid(request, uuid);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Deleting Contacts in the user's cv")
    @DeleteMapping
    public ResponseEntity<Void> deleteContacts(@PathVariable(name = "uuid") @IsCvExists String uuid) {
        log.debug("Input data for deleting Contacts: {}", uuid);
        contactsService.deleteContactsByCvUuid(uuid);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Update Contacts in user's cv")
    @PutMapping
    public ResponseEntity<ContactsResponseDto> updateContacts(
            @RequestBody @Valid ContactsRequestDto request,
            @PathVariable(name = "uuid") @IsCvExists String uuid
    ) {
        log.debug("Update data for Contacts: {}", request);
        ContactsResponseDto response = contactsService.updateContactsByCvUuid(request, uuid);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
