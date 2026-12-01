    package com.yagyasena.DTO;

import java.util.UUID;

public class ResponseUserDTO{

    private UUID userID;
    private String username;    
    private String email ;


    public UUID getUserID() {
        return userID;
    }
    public void setUserID(UUID userID) {
        this.userID = userID;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    @Override
    public String toString() {
        return "ResponseUserDTO [userID=" + userID + ", username=" + username + ", email=" + email + "]";
    }

    


    
}
