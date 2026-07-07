package com.example.HospitalManagement.Repo;

import com.example.HospitalManagement.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepo extends JpaRepository<Patient, Long> {
    Patient findByNameContainingIgnoreCase(String name);

}
