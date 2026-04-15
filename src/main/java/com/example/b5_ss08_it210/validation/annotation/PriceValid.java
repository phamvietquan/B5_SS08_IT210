package com.example.b5_ss08_it210.validation.annotation;


import com.example.b5_ss08_it210.validation.validator.PriceValidator;
import jakarta.validation.*;
import java.lang.annotation.*;

@Constraint(validatedBy = PriceValidator.class)
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface PriceValid {
    String message() default "Giá trẻ em phải <= giá người lớn";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
