package com.restaurant.session08_bai05.Bai05.validation;

import com.restaurant.session08_bai05.Bai05.dto.TourDto;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TourDtoValidationTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void shouldRejectInvalidTourCodeFormat() {
        TourDto dto = validDto();
        dto.setTourCode("BAD-001");

        Set<ConstraintViolation<TourDto>> violations = validator.validate(dto);

        assertTrue(containsProperty(violations, "tourCode"));
    }

    @Test
    void shouldRejectChildPriceGreaterThanAdultPrice() {
        TourDto dto = validDto();
        dto.setAdultPrice(new BigDecimal("100"));
        dto.setChildPrice(new BigDecimal("120"));

        Set<ConstraintViolation<TourDto>> violations = validator.validate(dto);

        assertTrue(containsProperty(violations, "childPrice"));
    }

    @Test
    void shouldRejectEndDateBeforeOrEqualStartDate() {
        TourDto dto = validDto();
        dto.setStartDate(LocalDate.now().plusDays(3));
        dto.setEndDate(LocalDate.now().plusDays(3));

        Set<ConstraintViolation<TourDto>> violations = validator.validate(dto);

        assertTrue(containsProperty(violations, "endDate"));
    }

    @Test
    void shouldRejectPastStartDate() {
        TourDto dto = validDto();
        dto.setStartDate(LocalDate.now().minusDays(1));

        Set<ConstraintViolation<TourDto>> violations = validator.validate(dto);

        assertTrue(containsProperty(violations, "startDate"));
    }

    @Test
    void shouldAcceptFullyValidPayload() {
        TourDto dto = validDto();

        Set<ConstraintViolation<TourDto>> violations = validator.validate(dto);

        assertFalse(containsProperty(violations, "tourCode"));
        assertFalse(containsProperty(violations, "childPrice"));
        assertFalse(containsProperty(violations, "startDate"));
        assertFalse(containsProperty(violations, "endDate"));
    }

    private TourDto validDto() {
        TourDto dto = new TourDto();
        dto.setTourCode("VN_12345");
        dto.setAdultPrice(new BigDecimal("1000000"));
        dto.setChildPrice(new BigDecimal("600000"));
        dto.setStartDate(LocalDate.now().plusDays(2));
        dto.setEndDate(LocalDate.now().plusDays(5));
        return dto;
    }

    private boolean containsProperty(Set<ConstraintViolation<TourDto>> violations, String propertyName) {
        return violations.stream().anyMatch(v -> propertyName.equals(v.getPropertyPath().toString()));
    }
}

