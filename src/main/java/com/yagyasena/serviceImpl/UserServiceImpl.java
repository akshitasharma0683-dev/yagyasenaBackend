package com.yagyasena.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.yagyasena.DTO.CreateUserRequestDto;
import com.yagyasena.DTO.ResponseUserDTO;
import com.yagyasena.DTO.UpdateUserRequestDTO;
import com.yagyasena.entity.User;
import com.yagyasena.exeptionHandler.UserNotFoundException;
import com.yagyasena.mapper.UserMapper;
import com.yagyasena.repository.UserRepo;
import com.yagyasena.service.*;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepo userrepo;
    private final UserMapper mapper;

    public UserServiceImpl(UserRepo userrepo, UserMapper mapper) {
        this.userrepo = userrepo;
        this.mapper = mapper;

    }

    @Override
    public ResponseUserDTO saveUser(CreateUserRequestDto userRequest) {

        User userObject = mapper.toEntity(userRequest);

        User userResponse = userrepo.save(userObject);

        return mapper.toResponseDTO(userResponse);

    }

    public ResponseUserDTO getUser(UUID id) {
        Optional<User> Optionaluserobject = userrepo.findById(id);
        User userObject = Optionaluserobject.orElseThrow(
                () -> new UserNotFoundException("user not found"));
        return mapper.toResponseDTO(userObject);

    }

    public void deleteUserById(UUID id) {
        
        userrepo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        userrepo.deleteById(id);
    }

    public List<ResponseUserDTO> getAllUser() {
        ResponseUserDTO responseObject;
        ArrayList<ResponseUserDTO> responseLst = new ArrayList<>();
        List<User> userLst = userrepo.findAll();
        for (User lst : userLst) {
            responseObject = mapper.toResponseDTO(lst);
            responseLst.add(responseObject);
        }
        return responseLst;

    }

    public ResponseUserDTO updateUser(UpdateUserRequestDTO user, UUID id) {

        Optional<User> Optionaluserobject = userrepo.findById(id);
        User userObject = Optionaluserobject.orElseThrow(
                () -> new UserNotFoundException("user not found"));

        mapper.toEntity(user, userObject);
        User u = userrepo.save(userObject);
        return mapper.toResponseDTO(u);

    }

}
