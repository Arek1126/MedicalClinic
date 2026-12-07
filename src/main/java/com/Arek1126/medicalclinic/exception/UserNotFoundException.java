package com.Arek1126.medicalclinic.exception;

import org.springframework.http.HttpStatus;

public class UserNotFoundException extends MedicalClinicException{

    public UserNotFoundException() {

        super("User Not Found", HttpStatus.NOT_FOUND);
    }
}
