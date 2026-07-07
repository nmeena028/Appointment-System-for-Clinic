package com.example.HospitalManagement.Service;

import com.example.HospitalManagement.Entity.Doctor;
import com.example.HospitalManagement.Entity.Patient;
import com.example.HospitalManagement.Repo.PatientRepo;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PatientService {

    private final PatientRepo patientRepo;

    public List<Patient> findAll() {
        return patientRepo.findAll();
    }

    public Patient FindByid(Long id) {
        return patientRepo.findById(id).orElseThrow();
    }

    public Patient findByName(String name) {
        return patientRepo.findByNameContainingIgnoreCase(name);
    }
}
