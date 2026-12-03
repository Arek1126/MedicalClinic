package com.Arek1126.medicalclinic.service;

import com.Arek1126.medicalclinic.exception.PatientAlreadyExistsException;
import com.Arek1126.medicalclinic.exception.PatientNotFoundException;
import com.Arek1126.medicalclinic.mapper.PatientMapper;
import com.Arek1126.medicalclinic.model.Patient;
import com.Arek1126.medicalclinic.model.PatientDTO;
import com.Arek1126.medicalclinic.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public List<PatientDTO> getAll() {
        return patientMapper.toDTOList(patientRepository.findAll());
    }

   public PatientDTO getByEmail(String email){
        Patient patient = patientRepository.findByEmailIgnoreCase(email)
                .orElseThrow(PatientNotFoundException::new);
        return patientMapper.toDTO(patient);
   }

   public PatientDTO save(Patient newPatient){
       if(patientRepository.findByEmailIgnoreCase(newPatient.getEmail()).isPresent()){
           throw new PatientAlreadyExistsException();
       }
       else {
           patientRepository.save(newPatient);
           return patientMapper.toDTO(newPatient);
       }
    }

   public void deleteByEmail(String email){
       Patient patient = patientRepository.findByEmailIgnoreCase(email)
                            .orElseThrow(PatientNotFoundException::new);
        patientRepository.delete(patient);
   }

    public PatientDTO modifyByEmail(String email, Patient modifiedPatient){
        patientRepository.findByEmailIgnoreCase(email)
                .orElseThrow(PatientNotFoundException::new);
        patientRepository.save(modifiedPatient);
        return patientMapper.toDTO(modifiedPatient);
    }

    public void changePassword(String email, String newPassword){
        Patient patient = patientRepository.findByEmailIgnoreCase(email).
                orElseThrow(PatientNotFoundException::new);
        patient.setPassword(newPassword);
        patientRepository.save(patient);

    }

    private PatientDTO mapToDTO(Patient patient){
        return new PatientDTO(patient.getLastName(), patient.getFirstName(), patient.getEmail());
    }
}
