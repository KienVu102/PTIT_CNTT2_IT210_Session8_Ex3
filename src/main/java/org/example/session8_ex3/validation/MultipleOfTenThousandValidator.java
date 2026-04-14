package org.example.session8_ex3.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfTenThousandValidator implements ConstraintValidator<MultipleOfTenThousand, Long> {

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {

        if (value == null) {
            return true;
        }

        boolean isGreaterOrEqualTo50k = value >= 50000;
        boolean isMultipleOf10k = value % 10000 == 0;

        return isGreaterOrEqualTo50k && isMultipleOf10k;
    }
}