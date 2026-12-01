package com.example.hospitalmanagement.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hospitalmanagement.model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
    List<Patient> findByAdmissionDateBetween(LocalDate startDate, LocalDate endDate);
    List<Patient> findByAilmentContainingIgnoreCase(String ailment);
    List<Patient> findByAssignedDoctorIgnoreCase(String doctorName);
}
