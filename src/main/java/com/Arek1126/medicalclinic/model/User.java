package com.Arek1126.medicalclinic.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.internal.build.AllowNonPortable;

@Entity
@Table(name = "users")
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue
    private Long user_id;
    private String username;
    private String password;

    @OneToOne(mappedBy = "user")
    private Patient patient;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
