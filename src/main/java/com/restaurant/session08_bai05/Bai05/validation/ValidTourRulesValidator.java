package com.restaurant.session08_bai05.Bai05.validation;

import com.restaurant.session08_bai05.Bai05.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ValidTourRulesValidator implements ConstraintValidator<ValidTourRules, TourDto> {

    @Override
    public boolean isValid(TourDto value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        boolean valid = true;
        context.disableDefaultConstraintViolation();

        BigDecimal adultPrice = value.getAdultPrice();
        BigDecimal childPrice = value.getChildPrice();
        if (adultPrice != null && childPrice != null && childPrice.compareTo(adultPrice) > 0) {
            context.buildConstraintViolationWithTemplate("Gia tre em phai nho hon hoac bang gia nguoi lon")
                    .addPropertyNode("childPrice")
                    .addConstraintViolation();
            valid = false;
        }

        LocalDate startDate = value.getStartDate();
        LocalDate endDate = value.getEndDate();
        if (startDate != null && endDate != null && !endDate.isAfter(startDate)) {
            context.buildConstraintViolationWithTemplate("Ngay ket thuc phai sau ngay khoi hanh")
                    .addPropertyNode("endDate")
                    .addConstraintViolation();
            valid = false;
        }

        return valid;
    }
}


