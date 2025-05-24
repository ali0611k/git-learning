package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.usecasses.RecommendationService;
import by.javaguru.profiler.usecasses.annotation.IsCvExists;
import by.javaguru.profiler.usecasses.dto.RecommendationRequestDto;
import by.javaguru.profiler.usecasses.dto.RecommendationResponseDto;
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

import java.util.List;

@Tag(name = "Recommendation Controller ", description = "API for working with Recommendation's")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cvs/{uuid}/recommendations")
@Slf4j
@Validated
public class RecommendationApiController {
    private final RecommendationService service;

    @Operation(summary = "Get all Recommendations by CurriculumVitaeUuid")
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<RecommendationResponseDto>> getRecommendations(@PathVariable(name = "uuid") @IsCvExists String uuid) {
        return new ResponseEntity<>(service.getByCvUuid(uuid), HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Save Recommendations")
    public ResponseEntity<List<RecommendationResponseDto>> save(@PathVariable(name = "uuid") @IsCvExists String uuid,
                                                                @RequestBody @Valid List<@Valid RecommendationRequestDto> dto) {
        return new ResponseEntity<>(service.add(uuid, dto), HttpStatus.CREATED);
    }

    @PutMapping
    @Operation(summary = "Update Recommendations")
    public ResponseEntity<List<RecommendationResponseDto>> update(@PathVariable(name = "uuid") @IsCvExists String uuid,
                                                                  @RequestBody List<@Valid RecommendationRequestDto> dto) {
        return new ResponseEntity<>(service.update(uuid, dto), HttpStatus.CREATED);
    }

    @DeleteMapping
    @Operation(summary = "Delete Recommendations")
    public ResponseEntity<Void> delete(@PathVariable(name = "uuid") @IsCvExists String uuid) {
        service.deleteByCvUuid(uuid);
        return ResponseEntity.ok().build();
    }
}
