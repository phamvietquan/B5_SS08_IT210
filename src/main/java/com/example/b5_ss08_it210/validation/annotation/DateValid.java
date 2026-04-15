package com.example.b5_ss08_it210.validation.annotation;


import com.example.b5_ss08_it210.validation.validator.DateValidator;
import jakarta.validation.*;
import java.lang.annotation.*;

@Constraint(validatedBy = DateValidator.class)
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface DateValid {
    String message() default "Ngày kết thúc phải sau ngày bắt đầu";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
