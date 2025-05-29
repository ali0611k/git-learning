package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.usecasses.InstitutionService;
import by.javaguru.profiler.usecasses.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@Tag(name = "Institution Controller", description = "API for working with Institution")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/institutions")
@Slf4j
@Validated
public class InstitutionApiController {

    private final InstitutionService institutionService;

    @Operation(summary = "Get all institutions list")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(mediaType = APPLICATION_JSON_VALUE,
                    array = @ArraySchema(schema = @Schema(implementation = InstitutionResponseDto.class))))
    @GetMapping
    public ResponseEntity<List<InstitutionResponseDto>> getAllInstitutions() {
        List<InstitutionResponseDto> institutions = institutionService.getInstitutions();
        log.debug("Returning {} institutions from database", institutions.size());
        return new ResponseEntity<>(institutions, HttpStatus.OK);
    }


    @PostMapping
    @Operation(summary = "Save institution")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Institution created successfully",
                    content = @Content(schema = @Schema(implementation = InstitutionResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "409", description = "Institution with this name already exists")
    })
    public ResponseEntity<InstitutionResponseDto> save(@RequestBody @NotNull @Valid InstitutionRequestDto institutionRequestDto) {

        log.debug("Input data for creating Institution: {} ", institutionRequestDto);
        InstitutionResponseDto institution = institutionService.save(institutionRequestDto);
        return new ResponseEntity<>(institution, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an institution by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Institution successfully deleted"),
            @ApiResponse(responseCode = "400", description = "Invalid institution ID format"),
            @ApiResponse(responseCode = "404", description = "Institution not found")
    })
    public ResponseEntity<Void> deleteInstitution(@PathVariable Long id) {

        log.debug("Input id of institution for deleting: {} ", id);
        institutionService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
