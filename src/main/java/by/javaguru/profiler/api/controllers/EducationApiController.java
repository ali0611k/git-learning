package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.usecasses.EducationService;
import by.javaguru.profiler.usecasses.annotation.IsCvExists;
import by.javaguru.profiler.usecasses.dto.EducationRequestDto;
import by.javaguru.profiler.usecasses.dto.EducationResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Education Controller", description = "API for working with Education")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cvs/{uuid}/education")
@Slf4j
@Validated
public class EducationApiController {

    private final EducationService educationService;

    @Operation(summary = "Save education in the user's cv")
    @PostMapping
    public ResponseEntity<EducationResponseDto> add(@RequestBody @Valid EducationRequestDto request,
                                                    @PathVariable(name = "uuid") @IsCvExists String uuid) {
        log.debug("Input data for creating CV education: {}", request);
        EducationResponseDto response = educationService.save(request, uuid);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Get education in the user's cv")
    @GetMapping
    public ResponseEntity<EducationResponseDto> getEducationByCvUuid(@PathVariable(name = "uuid") @IsCvExists String uuid) {
        log.debug("CV uuid for getting information: {}", uuid);
        EducationResponseDto response = educationService.getEducationByCvUuid(uuid);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
