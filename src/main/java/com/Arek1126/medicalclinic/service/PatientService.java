package com.Arek1126.medicalclinic.service;

import com.Arek1126.medicalclinic.exception.PatientAlreadyExistsException;
import com.Arek1126.medicalclinic.exception.PatientNotFoundException;
import com.Arek1126.medicalclinic.mapper.PatientMapper;
import com.Arek1126.medicalclinic.model.Patient;
import com.Arek1126.medicalclinic.model.PatientDTO;
import com.Arek1126.medicalclinic.repository.PatientJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientJPARepository patientJPARepository;
    private final PatientMapper patientMapper;

    public List<PatientDTO> getAll() {
        return patientMapper.toDTOList(patientJPARepository.findAll());
    }

   public PatientDTO getByEmail(String email){
        Patient patient = patientJPARepository.findByEmailIgnoreCase(email)
                .orElseThrow(PatientNotFoundException::new);
        return patientMapper.toDTO(patient);
   }

   public PatientDTO save(Patient newPatient){
       if(patientJPARepository.findByEmailIgnoreCase(newPatient.getEmail()).isPresent()){
           throw new PatientAlreadyExistsException();
       }
       else {
           patientJPARepository.save(newPatient);
           return patientMapper.toDTO(newPatient);
       }
    }

   public void deleteByEmail(String email){
       Patient patient = patientJPARepository.findByEmailIgnoreCase(email)
                            .orElseThrow(PatientNotFoundException::new);
        patientJPARepository.delete(patient);
   }

    public PatientDTO modifyByEmail(String email, Patient modifiedPatient){
        patientJPARepository.findByEmailIgnoreCase(email)
                .orElseThrow(PatientNotFoundException::new);
        patientJPARepository.save(modifiedPatient);
        return patientMapper.toDTO(modifiedPatient);
    }

    public void changePassword(String email, String newPassword){
        Patient patient = patientJPARepository.findByEmailIgnoreCase(email).
                orElseThrow(PatientNotFoundException::new);
        patient.setPassword(newPassword);
        patientJPARepository.save(patient);

    }

    private PatientDTO mapToDTO(Patient patient){
        return new PatientDTO(patient.getLastName(), patient.getFirstName(), patient.getEmail());
    }
}
