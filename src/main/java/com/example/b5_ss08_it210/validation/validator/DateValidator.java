package com.example.b5_ss08_it210.validation.validator;


import com.example.b5_ss08_it210.dto.TourDto;
import com.example.b5_ss08_it210.validation.annotation.DateValid;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DateValidator implements ConstraintValidator<DateValid, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {

        if (dto == null) return true;

        if (dto.getStartDate() == null || dto.getEndDate() == null) {
            return true;
        }

        return dto.getEndDate().isAfter(dto.getStartDate());
    }
}
