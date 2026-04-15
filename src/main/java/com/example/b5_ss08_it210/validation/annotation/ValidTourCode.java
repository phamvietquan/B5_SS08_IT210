package com.example.b5_ss08_it210.validation.annotation;


import com.example.b5_ss08_it210.validation.validator.TourCodeValidator;
import jakarta.validation.*;
import java.lang.annotation.*;

@Constraint(validatedBy = TourCodeValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidTourCode {
    String message() default "Sai format (VN_12345 hoặc INT_12345)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
