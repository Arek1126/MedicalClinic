package com.Arek1126.medicalclinic.controller;

import com.Arek1126.medicalclinic.model.Patient;
import com.Arek1126.medicalclinic.model.PatientDTO;
import com.Arek1126.medicalclinic.model.User;
import com.Arek1126.medicalclinic.model.UserDTO;
import com.Arek1126.medicalclinic.service.PatientService;
import com.Arek1126.medicalclinic.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @GetMapping
    public List<UserDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{username}")
    public UserDTO getByUsername(@PathVariable String username) {
        return service.getByUsername(username);
    }

    @PostMapping
    public ResponseEntity<UserDTO> save(@RequestBody User user){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(user));
    }

    @DeleteMapping("/{username}")
    public ResponseEntity<Void> deleteByUsername(@PathVariable String username){
        service.deleteByUsername(username);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{username}")
    public UserDTO modifyByUsername(@PathVariable String username, @RequestBody User user) {
        return service.modifyByUsername(username, user);
    }

    @PatchMapping("/{username}/password")
    public ResponseEntity<Void> changePassword(@PathVariable String username, @RequestBody String newPassword){
        service.changePassword(username, newPassword);
        return ResponseEntity.noContent().build();
    }
}
