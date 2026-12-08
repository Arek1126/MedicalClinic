package com.Arek1126.medicalclinic.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Doctor {
    @Id
    @GeneratedValue
    private long id;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String speciality;
    @ManyToMany
    @JoinTable(
            name = "doctors_clinics",
            joinColumns = @JoinColumn(name = "doctor_id"),
            inverseJoinColumns = @JoinColumn(name = "clinic_id"))
    private Set<Clinic> clinics;
    @OneToOne
    @NonNull
    @JoinColumn(name = "users", referencedColumnName = "user_id")
    private User user;
}
