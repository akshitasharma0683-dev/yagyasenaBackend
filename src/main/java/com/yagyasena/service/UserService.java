package com.yagyasena.service;

import java.util.List;
import java.util.UUID;

import com.yagyasena.DTO.CreateUserRequestDto;
import com.yagyasena.DTO.ResponseUserDTO;
import com.yagyasena.DTO.UpdateUserRequestDTO;

public interface UserService {

       ResponseUserDTO saveUser(CreateUserRequestDto user);
        public ResponseUserDTO getUser( UUID id);
      
        public void deleteUserById(UUID id);
      
        ResponseUserDTO updateUser(UpdateUserRequestDTO user, UUID id);
      public List<ResponseUserDTO> getAllUser();

}