package com.example.HospitalManagement.Controller;

import com.example.HospitalManagement.Dto.AppointmentDto;
import com.example.HospitalManagement.Entity.Appointment;
import com.example.HospitalManagement.Entity.Doctor;
import com.example.HospitalManagement.Service.AppointmentService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
@AllArgsConstructor
@CrossOrigin("*")
public class AppointmentController {

    @Autowired
    private final AppointmentService appointmentService;

    @GetMapping("appointment/getall")
    public ResponseEntity<List<AppointmentDto>> getAllDoctors(){
        return ResponseEntity.status(HttpStatus.OK).body(appointmentService.findAll());
    }

    @GetMapping("appointment/id/{id}")
    public ResponseEntity<AppointmentDto> getById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(appointmentService.FindByid(id));
    }

}
