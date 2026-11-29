package com.Arek1126.medicalclinic.service;

import com.Arek1126.medicalclinic.mapper.PatientMapper;
import com.Arek1126.medicalclinic.model.Patient;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class PatientControllerTest {

    @MockitoBean
    PatientService service;

    @Autowired
    PatientMapper patientMapper;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    MockMvc mockMvc;

    @Test
    void getAll_DataCorrect_PatientsReturned() throws Exception {
        //given
        List<Patient> patients = List.of(new Patient("marek.kowalski@example.com", "342mfp", "GFH987", "Marek", "Kowalski", "239282435", LocalDate.of(1983,2, 1)), new Patient("antonin@example.com","mfd912","ZXC314", "Antoni", "Nowak", "192642721", LocalDate.of(1987, 2, 4)));
        when(service.getAll()).thenReturn(patientMapper.toDTOList(patients));
        //when and then
        mockMvc.perform(MockMvcRequestBuilders.get("/patients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].email").value("marek.kowalski@example.com"))
                .andExpect(jsonPath("$[0].firstName").value("Marek"))
                .andExpect(jsonPath("$[0].lastName").value("Kowalski"))
                .andExpect(jsonPath("$[1].email").value("antonin@example.com"))
                .andExpect(jsonPath("$[1].firstName").value("Antoni"))
                .andExpect(jsonPath("$[1].lastName").value("Nowak"));
    }

    @Test
    void getByEmail_DataCorrect_PatientReturned() throws Exception {
        //given
        Patient patient = new Patient("marek.kowalski@example.com", "342mfp", "GFH987", "Marek", "Kowalski", "239282435", LocalDate.of(1983,2, 1));
        when(service.getByEmail("marek.kowalski@example.com")).thenReturn(patientMapper.toDTO(patient));
        //when and then
        mockMvc.perform(MockMvcRequestBuilders.get("/patients/{email}", patient.getEmail()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("marek.kowalski@example.com"))
                .andExpect(jsonPath("$.firstName").value("Marek"))
                .andExpect(jsonPath("$.lastName").value("Kowalski"));
    }

    @Test
    void save_DataCorrect_ShouldReturnPatient() throws Exception {
        //given
        Patient patient = new Patient("marek.kowalski@example.com", "342mfp", "GFH987", "Marek", "Kowalski", "239282435", LocalDate.of(1983,2, 1));
        when(service.save(patient)).thenReturn(patientMapper.toDTO(patient));
        //when and then
        mockMvc.perform(MockMvcRequestBuilders.post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(patient)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("marek.kowalski@example.com"))
                .andExpect(jsonPath("$.firstName").value("Marek"))
                .andExpect(jsonPath("$.lastName").value("Kowalski"));
    }

    @Test
    void deleteByEmail_DataCorrect_ShouldReturnNoContent() throws Exception {
        //given
        Patient patient = new Patient("marek.kowalski@example.com", "342mfp", "GFH987", "Marek", "Kowalski", "239282435", LocalDate.of(1983,2, 1));
        doNothing().when(service).deleteByEmail(patient.getEmail());
        //when and then
        mockMvc.perform(MockMvcRequestBuilders.delete("/patients/{email}", patient.getEmail()))
                .andExpect(status().isNoContent());
    }

    @Test
    void modifyByEmail_DataCorrect_ShouldReturnPatient() throws Exception {
        //given
        Patient patient = new Patient("marek.kowalski@example.com", "342mfp", "GFH987", "Marek", "Kowalski", "239282435", LocalDate.of(1983,2, 1));
        Patient patientsNewData =  new Patient("marek.kowalski@example.com","mfd912","ZXC314", "Antoni", "Nowak", "192642721", LocalDate.of(1987, 2, 4));
        when(service.modifyByEmail(patient.getEmail(), patientsNewData)).thenReturn(patientMapper.toDTO(patientsNewData));
        //when and then
        mockMvc.perform(MockMvcRequestBuilders.put("/patients/{email}", patient.getEmail())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(patientsNewData)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("marek.kowalski@example.com"))
                .andExpect(jsonPath("$.firstName").value("Antoni"))
                .andExpect(jsonPath("$.lastName").value("Nowak"));
    }

    @Test
    void changePassword_DataCorrect_ShouldReturnNoContent() throws Exception {
        //given
        Patient patient = new Patient("marek.kowalski@example.com", "342mfp", "GFH987", "Marek", "Kowalski", "239282435", LocalDate.of(1983,2, 1));
        String newPassword = "bcvw201";
        doNothing().when(service).changePassword(patient.getEmail(),newPassword);
        //when and then
        mockMvc.perform(MockMvcRequestBuilders.patch("/patients/{email}/password", patient.getEmail())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newPassword)))
                .andExpect(status().isNoContent());
    }
}
