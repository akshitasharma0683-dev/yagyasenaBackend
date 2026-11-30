package com.yagyasena.DTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;

public class CreateUserRequestDto{
    @NotBlank(message="username cant be blank , null or empty")
    private String userName;
    @NotBlank(message ="password cant be blank")
    @Size(min=8, max= 8, message="enter an 8 digit password")
    private String password;
    @NotBlank(message =" email cant be blank")
    @Email(message="enter a valid email address ")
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