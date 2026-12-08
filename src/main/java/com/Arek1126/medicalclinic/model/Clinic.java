package com.Arek1126.medicalclinic.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Clinic {

    @Id
    @GeneratedValue
    private long id;
    private String zipCode;
    private String city;
    @Column(unique = true)
    private String name;
    private String street;
    private String buildingNumber;
    @ManyToMany(mappedBy = "clinics")
    private Set<Doctor> doctors;
}
