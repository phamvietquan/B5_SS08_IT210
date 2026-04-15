package com.example.b5_ss08_it210.validation.annotation;


import com.example.b5_ss08_it210.validation.validator.StartDateValidator;
import jakarta.validation.*;
import java.lang.annotation.*;

@Constraint(validatedBy = StartDateValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface FutureOrPresentCustom {
    String message() default "Ngày phải từ hôm nay trở đi";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
