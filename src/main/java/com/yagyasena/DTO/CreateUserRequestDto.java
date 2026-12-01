package com.yagyasena.DTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
public class CreateUserRequestDto{
    @NotBlank(message="username cant be blank , null or empty")
    private String userName;
    @NotBlank(message = "Password cannot be blank")
    @Size(min = 8, max = 20, message = "Password must contain 8 to 20 characters")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,20}$", message = "Password must contain uppercase, lowercase, digit and special character")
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