package com.example.HospitalManagement.Service;


import com.example.HospitalManagement.Dto.AppointmentDto;
import com.example.HospitalManagement.Entity.Appointment;
import com.example.HospitalManagement.Entity.Doctor;
import com.example.HospitalManagement.Repo.AppointmentRepo;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AppointmentService {

    @Autowired
    private final AppointmentRepo appointmentRepo;

    public List<AppointmentDto> findAll() {
       return appointmentRepo.findAll().stream().map((appointment -> new AppointmentDto(appointment.getId(),appointment.getLocalDateTime(),appointment.getDoctor().getName(),appointment.getPatient().getName()))).toList();
    }

    public AppointmentDto FindByid(Long id) {
       Appointment appointment=appointmentRepo.findById(id).orElseThrow();
       return new AppointmentDto(appointment.getId(),appointment.getLocalDateTime(),appointment.getDoctor().getName(),appointment.getPatient().getName());
    }
}



