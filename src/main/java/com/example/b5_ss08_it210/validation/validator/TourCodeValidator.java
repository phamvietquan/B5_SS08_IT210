package com.example.b5_ss08_it210.validation.validator;


import com.example.b5_ss08_it210.validation.annotation.ValidTourCode;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TourCodeValidator implements ConstraintValidator<ValidTourCode, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return true;
        return value.matches("^(VN|INT)_\\d{5}$");
    }
}
