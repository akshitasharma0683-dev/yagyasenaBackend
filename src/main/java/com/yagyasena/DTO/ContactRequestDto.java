package com.yagyasena.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class ContactRequestDto {

    @NotBlank(message = "Contact name cannot be blank")
    private String contactName;

    @NotBlank(message = "Contact number cannot be blank")
    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Enter a valid contact number")
    private String contactNumber;

    @Email(message = "Enter a valid email address")
    private String email;

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Getters and setters
    
}