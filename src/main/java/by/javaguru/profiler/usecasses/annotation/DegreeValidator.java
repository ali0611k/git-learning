package by.javaguru.profiler.usecasses.annotation;

import by.javaguru.profiler.usecasses.DegreeService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DegreeValidator implements ConstraintValidator<DegreeValidation, Long> {

    private final DegreeService degreeService;

    @Override
    public boolean isValid(Long id, ConstraintValidatorContext cxt) {
        if (id == null) {
            return true;
        }
        return degreeService.isDegreeExist(id);
    }
}