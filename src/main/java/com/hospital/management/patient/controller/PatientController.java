package com.hospital.management.patient.controller;

import com.hospital.management.doctor.dto.DoctorResponse;
import com.hospital.management.patient.dto.PatientAppointmentRequest;
import com.hospital.management.patient.dto.PatientAppointmentResponse;
import com.hospital.management.patient.dto.PatientDoctorResponse;
import com.hospital.management.patient.dto.PatientRegisterRequest;
import com.hospital.management.patient.dto.PatientResponse;
import com.hospital.management.patient.dto.PatientUpdateRequest;
import com.hospital.management.patient.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import java.nio.file.AccessDeniedException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/v1/patients")
@Tag(name = "Patients", description = "Patient chart APIs. Only update is implemented as a reference slice.")
@SecurityRequirement(name = "bearerAuth")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    @Operation(summary = "Update a patient", description = "Fully replaces mutable patient fields. Requires ADMIN or DOCTOR role.")
    @ApiResponse(responseCode = "200", description = "Patient updated", content = @Content(schema = @Schema(implementation = PatientResponse.class)))
    @ApiResponse(responseCode = "400", description = "Validation failed", content = @Content)
    @ApiResponse(responseCode = "401", description = "Missing or invalid token", content = @Content)
    @ApiResponse(responseCode = "403", description = "Insufficient role", content = @Content)
    @ApiResponse(responseCode = "404", description = "Patient not found", content = @Content)
    @ApiResponse(responseCode = "409", description = "Medical record number conflict", content = @Content)
    public PatientResponse update(@PathVariable("id") String id, @Valid @RequestBody PatientUpdateRequest request) {
        return patientService.update(id, request);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    @Operation(summary = "Resgister a patient", description = "Register a patient fields. Requires ADMIN or DOCTOR role.")
    @ApiResponse(responseCode = "200", description = "Patient registered", content = @Content(schema = @Schema(implementation = PatientResponse.class)))
    @ApiResponse(responseCode = "400", description = "Validation failed", content = @Content)
    @ApiResponse(responseCode = "401", description = "Missing or invalid token", content = @Content)
    @ApiResponse(responseCode = "403", description = "Insufficient role", content = @Content)
    @ApiResponse(responseCode = "404", description = "user not found", content = @Content)
    @ApiResponse(responseCode = "409", description = "Medical record number conflict", content = @Content)
    public PatientResponse register(@Valid @RequestBody PatientRegisterRequest request) {
        System.out.print("Registered");
        return patientService.register(request);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    @Operation(summary = "view a patient", description = "Displays patient information. Requires ADMIN or existing DOCTOR or PATIENT role.")
    @ApiResponse(responseCode = "200", description = "patient  found", content = @Content(schema = @Schema(implementation = DoctorResponse.class)))

    @ApiResponse(responseCode = "403", description = "Is unauthorized", content = @Content)

    @ApiResponse(responseCode = "404", description = "patient not found", content = @Content)

    public PatientResponse viewPatient(@PathVariable String id) throws Exception {
        return patientService.viewPatient(id);
    }

    @GetMapping(value = "/search", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    @Operation(summary = "search doctors", description = "Displays doctors information. Requires ADMIN or existing DOCTOR or signed USER(PATIENT) role.")
    @ApiResponse(responseCode = "200", description = "Doctor name found and details displayed", content = @Content(schema = @Schema(implementation = DoctorResponse.class)))

    @ApiResponse(responseCode = "403", description = "Is unauthorized", content = @Content)

    public Page<PatientDoctorResponse> searchPatientsByName(@RequestParam String fullName,
            @RequestParam("page") int page,
            @RequestParam("sizePerPage") int sizePerPage) {
        Pageable pageable = PageRequest.of(page, sizePerPage);

        return patientService.searchPatientsByName(fullName, pageable);
    }

    @DeleteMapping(value = "/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    @Operation(summary = "delete a patient", description = "delete patient details. Requires ADMIN or existing DOCTOR role.")
    @ApiResponse(responseCode = "200", description = "patient deleted", content = @Content(schema = @Schema(implementation = PatientResponse.class)))
    @ApiResponse(responseCode = "400", description = "Validation failed", content = @Content)
    @ApiResponse(responseCode = "403", description = "Insufficient role", content = @Content)
    @ApiResponse(responseCode = "404", description = "patient not found", content = @Content)

    public String deleteAPatient(@PathVariable("id") String id) {
        return patientService.deleteAPatient(id);

    }

    @PostMapping(value = "/book", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('PATIENT')")
    @Operation(summary = "book an appointment", description = "book an appointment for a patient . Requires Patientrole.")
    @ApiResponse(responseCode = "200", description = "Patient appointment booked", content = @Content(schema = @Schema(implementation = PatientAppointmentResponse.class)))
    @ApiResponse(responseCode = "400", description = "Validation failed", content = @Content)
    @ApiResponse(responseCode = "401", description = "Missing or invalid token", content = @Content)
    @ApiResponse(responseCode = "403", description = "Insufficient role", content = @Content)
    public PatientAppointmentResponse bookAnAppointment(@Valid @RequestBody PatientAppointmentRequest request) {
        return patientService.bookAnAppointement(request);
    }

    @DeleteMapping(value = "/appointment/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    // @PreAuthorize("hasAnyRole('PATIENT','DOCTOR','ADMIN')")
    // @PreAuthorize(value = "hasAuthority('ADMIN','DOCTOR')"
    // + "or authentication.principal.equals(#post.user) ")
    @PreAuthorize(value = "hasRole('PATIENT')" + "and authentication.principal.equals(#patientId) ")

    @Operation(summary = "cancel an appointment", description = "cancel an appointment for a patient . Requires Patient,doctor,admin role.")
    @ApiResponse(responseCode = "200", description = "Patient appointment cancelled", content = @Content(schema = @Schema(implementation = PatientAppointmentResponse.class)))
    @ApiResponse(responseCode = "400", description = "Validation failed", content = @Content)
    @ApiResponse(responseCode = "401", description = "Missing or invalid token", content = @Content)
    @ApiResponse(responseCode = "403", description = "Insufficient role", content = @Content)
    public String cancelAnAppointment(String senderId, @PathVariable("id") String id) throws AccessDeniedException {
        return patientService.cancelAnAppointment(id);
    }
}