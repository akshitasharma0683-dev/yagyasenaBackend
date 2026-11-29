package com.yagyasena.mapper;

import org.springframework.stereotype.Component;

import com.yagyasena.DTO.ResponseUserDTO;
import com.yagyasena.DTO.createUserDTO;
import com.yagyasena.DTO.updateUserDTO;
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

    public User toEntity(createUserDTO request){
        User u = new User();
        u.setUserName(request.getUsername());
        u.setPassword(request.getPassword());
        u.setEmail(request.getEmail());

        return u;

    }

    public void  toEntity(updateUserDTO request, User u) {
        if (request.getUsername()!=null) {
            u.setUserName(request.getUsername());
        }

        if(request.getPassword()!=null){
        u.setPassword(request.getPassword());
        }
        if (request.getEmail()!=null) {
            u.setEmail(request.getEmail());

        }


    }


}
