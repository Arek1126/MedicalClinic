package com.Arek1126.medicalclinic.service;

import com.Arek1126.medicalclinic.exception.UserAlreadyExistsException;
import com.Arek1126.medicalclinic.exception.UserNotFoundException;
import com.Arek1126.medicalclinic.mapper.UserMapper;
import com.Arek1126.medicalclinic.model.Patient;
import com.Arek1126.medicalclinic.model.User;
import com.Arek1126.medicalclinic.model.UserDTO;
import com.Arek1126.medicalclinic.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public List<UserDTO> getAll() {
        return userMapper.toDTOList(userRepository.findAll());
    }

    public UserDTO getByUsername(String username){
        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(UserNotFoundException::new);
        return userMapper.toDTO(user);
    }

    public UserDTO save(User newUser){
        if(userRepository.findByUsernameIgnoreCase(newUser.getUsername()).isPresent()){
            throw new UserAlreadyExistsException();
        }
        else {
            userRepository.save(newUser);
            return userMapper.toDTO(newUser);
        }
    }

    public void deleteByUsername(String username){
        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(UserNotFoundException::new);
        userRepository.delete(user);
    }

    public UserDTO modifyByUsername(String username, User modifiedUser){
        userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(UserNotFoundException::new);
        userRepository.save(modifiedUser);
        return userMapper.toDTO(modifiedUser);
    }

    public void changePassword(String username, String newPassword){
        User user = userRepository.findByUsernameIgnoreCase(username).
                orElseThrow(UserNotFoundException::new);
        user.setPassword(newPassword);
        userRepository.save(user);

    }

    private UserDTO mapToDTO(User user){
        return new UserDTO(user.getUsername());
    }
}
