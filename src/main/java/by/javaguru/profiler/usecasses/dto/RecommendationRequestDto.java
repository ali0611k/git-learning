package by.javaguru.profiler.usecasses.dto;

import by.javaguru.profiler.usecasses.annotation.PhoneCodeValidation;
import by.javaguru.profiler.usecasses.util.ValidationConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import org.hibernate.validator.constraints.Length;

@Builder(setterPrefix = "with")
public record RecommendationRequestDto(
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_RECOMMENDATION_FULL_NAME)
        @Length(max = 40, message = "Maximum length of fullName is 40 symbols")
        @Schema(defaultValue = "Ivan Ivanov", description = "Full name")
        String fullName,
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_COMPANY_NAME)
        @Length(max = 40, message = "Maximum length of company is 40 symbols")
        @Schema(defaultValue = "Google", description = "Company Name")
        String company,
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_POSITION_AND_DUTIES)
        @Length(max = 40, message = "Maximum length of position is 40 symbols")
        @Schema(defaultValue = "Middle", description = "Position")
        String position,
        @PhoneCodeValidation
        @NotNull(message = "Field must not be null")
        @Schema(defaultValue = "1", description = "Recommendation id")
        Long phoneCodeId,
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_CELL_PHONE)
        @Length(max = 25, message = "Maximum length of phoneNumber is 25 symbols")
        @Schema(defaultValue = "7999123567", description = "Phone Number")
        String phoneNumber,
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_EMAIL)
        @Length(max = 50, message = "Maximum length of email is 50 symbols")
        @Schema(defaultValue = "ivan@mail.ru", description = "Email address")
        String email,
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_LINKEDIN_PROFILE)
        @Schema(defaultValue = "https://linkedin.com/in/ivanivanov", description = "Linkedin profile")
        String linkedIn,
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_TELEGRAM)
        @Length(max = 50, message = "Maximum length of telegram is 50 symbols")
        @Schema(defaultValue = "@ivan_telegram", description = "Telegram profile")
        String telegram,
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_CELL_PHONE)
        @Length(max = 50, message = "Maximum length of viber is 50 symbols")
        @Schema(defaultValue = "80991234567", description = "Viber profile")
        String viber,
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_CELL_PHONE)
        @Length(max = 50, message = "Maximum length of whatsUp is 50 symbols")
        @Schema(defaultValue = "79161234567", description = "WhatsUp profile")
        String whatsApp,
        @Pattern(regexp = ValidationConstants.REGEXP_VALIDATE_DESCRIPTION)
        @Schema(defaultValue = "Good job!", description = "Recommendation profile")
        String recommendations) {
}
