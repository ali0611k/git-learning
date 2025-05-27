package by.javaguru.profiler.api.controllers;


import by.javaguru.profiler.usecasses.DegreeService;
import by.javaguru.profiler.usecasses.dto.DegreeRequestDto;
import by.javaguru.profiler.usecasses.dto.DegreeResponseDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@Tag(name = "Degree Controller", description = "API for working with degrees")
@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/api/v1/degrees")
public class DegreeApiController {
    private final DegreeService degreeService;

    @Operation(summary = "get all degrees list")
    @ApiResponse(responseCode = "200", description = "OK",
                    content = @Content(mediaType = APPLICATION_JSON_VALUE,
                             array = @ArraySchema(schema = @Schema(implementation = DegreeResponseDto.class)))
    )
    @GetMapping
    ResponseEntity<List<DegreeResponseDto>> getDegrees(){
        List<DegreeResponseDto> degreeResponseDtos = degreeService.getDegrees();
        return new ResponseEntity<>(degreeResponseDtos, HttpStatus.OK);
    }

    @Operation(summary = "Create degree")
    @ApiResponse(responseCode =  "201", description = "degree created successfully")
    @PostMapping
    ResponseEntity<Long> create(@RequestBody @Valid DegreeRequestDto dto){
        Long degreeId = degreeService.create(dto);
        return new ResponseEntity<>(degreeId, HttpStatus.CREATED);

    }
}
