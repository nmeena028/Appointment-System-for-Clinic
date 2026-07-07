package com.example.HospitalManagement.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String image;

    private Long age;

    @Enumerated(EnumType.STRING)
    private  Gender gender;

    private String Address;

    @OneToMany(mappedBy = "patient")
    @JsonManagedReference//(Parent side) this is used to stop the Infinite Recursion
    private List<Appointment> appointmentList;
}
