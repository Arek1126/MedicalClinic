package com.Arek1126.medicalclinic.model;

import jakarta.persistence.*;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;

@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Patient {

    @Id
    @GeneratedValue
    private long id;
    private String email;
    private String password;
    private String idCardNumber;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private LocalDate birthday;
    @OneToOne
    @NonNull
    @JoinColumn(name = "users", referencedColumnName = "user_id")
    private User user;

    public Patient(String email, String password, String idCardNumber, String firstName, String lastName, String phoneNumber, LocalDate birthday, String username) {
        this.user = new User(password,username);
        this.email = email;
        this.password = password;
        this.idCardNumber = idCardNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.birthday = birthday;
    }
}
