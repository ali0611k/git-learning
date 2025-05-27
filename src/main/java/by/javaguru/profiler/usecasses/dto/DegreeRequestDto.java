package by.javaguru.profiler.usecasses.dto;

import by.javaguru.profiler.usecasses.util.ValidationConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import org.hibernate.validator.constraints.Length;

@Builder(setterPrefix = "with")
public record DegreeRequestDto(

        @NotBlank
        @Schema(defaultValue = "Degree name", description = "Degree name")
        @NotNull(message = "Field must not be null")
        @Length(max = 255, message = "Degree name is too long, the max number of symbols is 255")
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_DEGREE, message = "invalid degree name")
        String name
) {
}
