package com.example.HospitalManagement.Controller;


import com.example.HospitalManagement.Dto.DoctorDto;
import com.example.HospitalManagement.Entity.Doctor;
import com.example.HospitalManagement.Service.DoctorService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import javax.print.Doc;
import java.util.List;

@Controller
@CrossOrigin("*")
@AllArgsConstructor
public class DoctorController {

    @Autowired
    private final DoctorService doctorService;

    @GetMapping("doctor/getall")
    public ResponseEntity<List<DoctorDto>> getAllDoctors(){
        return ResponseEntity.status(HttpStatus.OK).body(doctorService.findAll());
    }

    @GetMapping("doctor/id/{id}")
    public ResponseEntity<DoctorDto> getById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(doctorService.FindByid(id));
    }

    @GetMapping("doctor/name/{name}")
    public  ResponseEntity<DoctorDto> getByName(@PathVariable String name){
        return ResponseEntity.status(HttpStatus.OK).body(doctorService.findByName(name));
    }
}
