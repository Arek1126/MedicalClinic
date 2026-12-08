package com.Arek1126.medicalclinic.mapper;

import com.Arek1126.medicalclinic.model.Patient;
import com.Arek1126.medicalclinic.model.PatientDTO;
import com.Arek1126.medicalclinic.model.User;
import com.Arek1126.medicalclinic.model.UserDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDTO toDTO(User user);
    List<UserDTO> toDTOList(List<User>users);
}
