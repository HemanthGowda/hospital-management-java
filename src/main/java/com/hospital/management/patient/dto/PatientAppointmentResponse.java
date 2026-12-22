package com.hospital.management.patient.dto;

import java.time.LocalTime;

public record PatientAppointmentResponse(
        String id,
        String doctorName,
        String reason,
        LocalTime time) {

}
