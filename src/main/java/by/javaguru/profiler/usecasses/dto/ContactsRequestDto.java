package by.javaguru.profiler.usecasses.dto;

import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.usecasses.annotation.DateBottomLimitValidation;
import by.javaguru.profiler.usecasses.annotation.DateUpperLimitFromNowValidation;
import by.javaguru.profiler.usecasses.annotation.PhoneCodeValidation;
import by.javaguru.profiler.usecasses.util.Periodic;
import by.javaguru.profiler.usecasses.util.Sequencable;
import by.javaguru.profiler.usecasses.util.ValidationConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.time.Year;


@Builder(setterPrefix = "with")
public record ContactsRequestDto(

        @PhoneCodeValidation
        @NotNull(message = "PhoneCode number must not be null")
        @Min(value = 1, message = "PhoneCode number must not be less than 1")
        Long phoneCodeId,

        @NotNull(message = "PhoneNumber name must not be null")
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_CELL_PHONE, message = "Invalid PhoneNumber")
        @Length(max = 50, message = "PhoneNumber name is too long, the max number of symbols is 50")
        @Schema(defaultValue = "291112233", description = "PhoneNumber")
        String phoneNumber,

        @NotNull(message = "Email name must not be null")
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_EMAIL, message = "Invalid Email")
        @Length(max = 100, message = "Email name is too long, the max number of symbols is 100")
        @Schema(defaultValue = "user@gmail.com", description = "Email")
        String email,

        @NotNull(message = "Skype name must not be null")
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_SKYPE, message = "Invalid Skype name")
        @Length(max = 50, message = "Skype name is too long, the max number of symbols is 50")
        @Schema(defaultValue = "live:irina_18", description = "Skype Name")
        String skype,

        @NotNull(message = "LinkedIn name must not be null")
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_SITE, message = "Invalid linkedin link")
        @Length(max = 50, message = "LinkedIn name is too long, the max number of symbols is 50")
        @Schema(defaultValue = "https://www.linkedin.com/example", description = "LinkedIn Name")
        String linkedin,

        @NotNull(message = "Portfolio name must not be null")
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_SITE, message = "Invalid portfolio link")
        @Length(max = 50, message = "Portfolio name is too long, the max number of symbols is 50")
        @Schema(defaultValue = "https://www.example.com/", description = "Portfolio Name")
        String portfolio
) {
}
