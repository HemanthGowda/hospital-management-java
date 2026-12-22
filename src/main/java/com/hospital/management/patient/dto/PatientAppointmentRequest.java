package com.hospital.management.patient.dto;

import java.time.LocalTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PatientAppointmentRequest(
        @NotBlank(message = "id is required") String id,
        @NotBlank(message = "doctorName is required") String doctorName,
        @NotBlank(message = "reason is required") @Size(min = 1, max = 500, message = "Full name must be between 2 and 160 characters") String reason,
        LocalTime time)

{

}
