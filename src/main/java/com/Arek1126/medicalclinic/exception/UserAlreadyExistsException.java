package com.Arek1126.medicalclinic.exception;

import org.springframework.http.HttpStatus;

public class UserAlreadyExistsException extends MedicalClinicException{

    public UserAlreadyExistsException(){
        super("User Already Exists", HttpStatus.CONFLICT);
    }
}
