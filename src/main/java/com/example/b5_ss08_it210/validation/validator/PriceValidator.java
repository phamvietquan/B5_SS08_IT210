package com.example.b5_ss08_it210.validation.validator;



import com.example.b5_ss08_it210.dto.TourDto;
import com.example.b5_ss08_it210.validation.annotation.PriceValid;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PriceValidator implements ConstraintValidator<PriceValid, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {
        if (dto == null) return true;
        return dto.getChildPrice() <= dto.getAdultPrice();
    }
}
