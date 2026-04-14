package com.restaurant.session08_bai05.Bai05.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TourCodeValidator implements ConstraintValidator<TourCode, String> {

    private static final String TOUR_CODE_REGEX = "^(VN|INT)_\\d{5}$";

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.trim().isEmpty()) {
            return true;
        }
        return value.matches(TOUR_CODE_REGEX);
    }
}

