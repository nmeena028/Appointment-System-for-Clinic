package com.example.HospitalManagement.Service;

import com.example.HospitalManagement.Dto.DoctorDto;
import com.example.HospitalManagement.Entity.Doctor;
import com.example.HospitalManagement.Repo.DoctorRepo;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.util.List;

@Service
@AllArgsConstructor
public class DoctorService {

    private final DoctorRepo doctorRepo;

    public List<DoctorDto> findAll() {

        return doctorRepo.findAll().stream().map((doctor)-> new DoctorDto(doctor.getId(), doctor.getName(),doctor.getQualification())).toList();
    }

    public DoctorDto FindByid(Long id) {

       Doctor doctor= doctorRepo.findById(id).orElseThrow();
       return new DoctorDto(doctor.getId(),doctor.getName(),doctor.getQualification());
    }

    public DoctorDto findByName(String name) {
        Doctor doctor= doctorRepo.findByNameContainingIgnoreCase(name);
        return new DoctorDto(doctor.getId(),doctor.getName(),doctor.getQualification());
    }
}
