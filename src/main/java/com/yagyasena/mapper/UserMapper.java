package com.yagyasena.mapper;

import org.springframework.stereotype.Component;

import com.yagyasena.DTO.ResponseUserDTO;
import com.yagyasena.DTO.CreateUserRequestDto;
import com.yagyasena.DTO.UpdateUserRequestDTO;
import com.yagyasena.entity.User;
@Component 
public class UserMapper {
    

    public ResponseUserDTO toResponseDTO(User user){

        ResponseUserDTO response = new ResponseUserDTO();
       
         response.setUserID(user.getUserID());
         response.setUsername(user.getUserName());
         response.setEmail(user.getEmail());

         return response;
    }

    public User toEntity(CreateUserRequestDto request){
        User u = new User();
        u.setUserName(request.getUserName());
        u.setPassword(request.getPassword());
        u.setEmail(request.getEmail());

        return u;

    }

    public void  toEntity(UpdateUserRequestDTO request, User u) {
        if (request.getUserName()!=null) {
            u.setUserName(request.getUserName());
        }

        if(request.getPassword()!=null){
        u.setPassword(request.getPassword());
        }
        if (request.getEmail()!=null) {
            u.setEmail(request.getEmail());

        }


    }


}
