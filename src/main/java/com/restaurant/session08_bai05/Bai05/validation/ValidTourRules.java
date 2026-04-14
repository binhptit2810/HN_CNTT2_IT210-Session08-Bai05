package com.restaurant.session08_bai05.Bai05.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Constraint(validatedBy = ValidTourRulesValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidTourRules {
    String message() default "Du lieu tour khong hop le";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}


