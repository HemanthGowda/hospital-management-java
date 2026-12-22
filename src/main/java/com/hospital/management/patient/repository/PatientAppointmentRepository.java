package com.hospital.management.patient.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.google.common.base.Optional;
import com.hospital.management.patient.model.PatientAppointmentDocument;
import com.hospital.management.patient.model.PatientDocument;

public interface PatientAppointmentRepository extends MongoRepository<PatientAppointmentDocument, String> {
}
