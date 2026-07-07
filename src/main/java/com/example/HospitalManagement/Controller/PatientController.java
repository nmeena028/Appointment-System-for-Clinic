package com.example.HospitalManagement.Controller;

import com.example.HospitalManagement.Entity.Doctor;
import com.example.HospitalManagement.Entity.Patient;
import com.example.HospitalManagement.Repo.PatientRepo;
import com.example.HospitalManagement.Service.PatientService;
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
@CrossOrigin("*")
@AllArgsConstructor
public class PatientController {

    @Autowired
    private  final PatientService patientService;

    @GetMapping("patient/getall")
    public ResponseEntity<List<Patient>> getAllDoctors(){
        return ResponseEntity.status(HttpStatus.OK).body(patientService.findAll());
    }

    @GetMapping("patient/id/{id}")
    public ResponseEntity<Patient> getById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(patientService.FindByid(id));
    }

    @GetMapping("patient/name/{name}")
    public  ResponseEntity<Patient> getByName(@PathVariable String name){
        return ResponseEntity.status(HttpStatus.OK).body(patientService.findByName(name));
    }
}
