package com.yagyasena.DTO;
import jakarta.validation.constraints.Email;

public class UpdateUserRequestDTO{
    private String userName;
    private String password;
    @Email(message="Enter a valid email")
    private String email ;
    
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    @Override
    public String toString() {
        return "updateUserDTO [userName=" + userName + ", password=" + password + ", email=" + email + "]";
    }

    
}