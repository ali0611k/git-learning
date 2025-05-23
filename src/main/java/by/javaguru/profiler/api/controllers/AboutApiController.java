package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.usecasses.AboutService;
import by.javaguru.profiler.usecasses.annotation.IsCvExists;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "About Controller", description = "API for working with about")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cvs/{uuid}/about")
@Validated
public class AboutApiController {

    private final AboutService aboutService;

    @Operation(summary = "Save about in user's cv")
    @PostMapping
    public ResponseEntity<AboutResponseDto> addAbout(
            @RequestBody @Valid AboutRequestDto aboutRequestDto,
            @PathVariable(name = "uuid") @IsCvExists String uuid) {
        return ResponseEntity.status(HttpStatus.CREATED).body(aboutService.save(uuid, aboutRequestDto));
    }

    @Operation(summary = "Get about form user's cv")
    @GetMapping
    public ResponseEntity<AboutResponseDto> getAbout(
            @PathVariable(name = "uuid") @IsCvExists String uuid) {
        return ResponseEntity.ok(aboutService.get(uuid));
    }

    @Operation(summary = "Update about in user's cv")
    @PutMapping
    public ResponseEntity<AboutResponseDto> updateAbout(
            @RequestBody @Valid AboutRequestDto aboutRequestDto,
            @PathVariable(name = "uuid") @IsCvExists String uuid
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(aboutService.update(uuid, aboutRequestDto));

    }

    @Operation(summary = "Delete about from user's cv")
    @DeleteMapping
    public ResponseEntity<Void> deleteAbout(
            @PathVariable @IsCvExists String uuid
    ) {
        aboutService.delete(uuid);
        return ResponseEntity.noContent().build();
    }
}
