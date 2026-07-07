package com.example.HospitalManagement.Entity;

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
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String image;

    private String name;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String qualification;

    @OneToMany(mappedBy = "doctor")
    @JsonManagedReference//(Parent side) this is used to stop the Infinite Recursion
    private List<Appointment> appointmentList;
}
