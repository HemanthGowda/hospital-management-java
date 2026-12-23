package com.hospital.management.patient.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.hospital.management.patient.model.PatientAppointmentDocument;

public interface PatientAppointmentRepository extends MongoRepository<PatientAppointmentDocument, String> {
}
