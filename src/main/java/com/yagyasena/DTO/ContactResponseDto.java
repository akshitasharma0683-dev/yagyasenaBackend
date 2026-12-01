package com.yagyasena.DTO;

import java.time.LocalDateTime;
import java.util.*;

public class ContactResponseDto {
    private UUID contactID;
    private String contactName;
    private String contactNumber;
    private String email;
    private LocalDateTime createdAT;
    
    public UUID getContactID() {
        return contactID;
    }
    public void setContactID(UUID contactID) {
        this.contactID = contactID;
    }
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
    public LocalDateTime getCreatedAT() {
        return createdAT;
    }
    public void setCreatedAT(LocalDateTime createdAT) {
        this.createdAT = createdAT;
    }

    
}
