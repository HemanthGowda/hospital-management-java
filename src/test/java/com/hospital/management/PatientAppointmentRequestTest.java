package com.hospital.management;

import static org.junit.jupiter.api.Assertions.assertFalse;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.hospital.management.patient.dto.PatientAppointmentRequest;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

public class PatientAppointmentRequestTest {
    private static Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
}

 @Test
    void rejectsIfPatientIdIsBlank() {
        LocalTime time = LocalTime.now();
        PatientAppointmentRequest request = new PatientAppointmentRequest(
                "",
                "abc",
                "gavshga",
                time);

        Set<ConstraintViolation<PatientAppointmentRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
    }
     @Test
    void rejectsIfPatientIdIsNull() {
        LocalTime time = LocalTime.now();
        PatientAppointmentRequest request = new PatientAppointmentRequest(
                null,
                "abc",
                "gavshga",
                time);

        Set<ConstraintViolation<PatientAppointmentRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
    }
     @Test
    void rejectsIfDoctorNameIsNull() {
        LocalTime time = LocalTime.now();
        PatientAppointmentRequest request = new PatientAppointmentRequest(
                "a",
                null,
                "gavshga",
                time);

        Set<ConstraintViolation<PatientAppointmentRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
    }
    
    @Test
    void rejectsIfreasonIsBelowRange() {
        LocalTime time = LocalTime.now();
        PatientAppointmentRequest request = new PatientAppointmentRequest(
                "a",
                "aa",
                "",
                time);

        Set<ConstraintViolation<PatientAppointmentRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
    }
     @Test
    void rejectsIfreasonIsAboveRange() {
        LocalTime time = LocalTime.now();
                String reason = "xy".repeat(41);

        PatientAppointmentRequest request = new PatientAppointmentRequest(
                "a",
                "aa",
                reason,
                time);

        Set<ConstraintViolation<PatientAppointmentRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
    }

    

}