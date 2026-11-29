package com.yagyasena.service;

import java.util.List;

import com.yagyasena.DTO.CreateUserRequestDto;
import com.yagyasena.DTO.ResponseUserDTO;
import com.yagyasena.DTO.UpdateUserRequestDTO;

public interface UserService {

       ResponseUserDTO saveUser(CreateUserRequestDto user);
        public ResponseUserDTO getUser( Long id);
      
        public void deleteUserById(Long id);
      
        ResponseUserDTO updateUser(UpdateUserRequestDTO user, Long id);
      public List<ResponseUserDTO> getAllUser();

}