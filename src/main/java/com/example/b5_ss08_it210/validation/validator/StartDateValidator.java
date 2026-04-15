package com.example.b5_ss08_it210.validation.validator;


import com.example.b5_ss08_it210.validation.annotation.FutureOrPresentCustom;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class StartDateValidator implements ConstraintValidator<FutureOrPresentCustom, LocalDate> {

    @Override
    public boolean isValid(LocalDate value, ConstraintValidatorContext context) {
        if (value == null) return true;
        return !value.isBefore(LocalDate.now());
    }
}
