package com.yagyasena.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;

@Entity
public class Contact {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID contactID;
    

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    private String contactName;
    private String contactNumber;
    private String email;
    private LocalDateTime createdAT;

    @PrePersist
    protected void onCreate() {
        createdAT = LocalDateTime.now();
    }

    public Contact() {

    }

    public Contact(User user, String contactName, String contactNumber, String email, LocalDateTime createdAt) {
        this.user = user;
        this.contactName = contactName;
        this.contactNumber = contactNumber;
        this.email = email;
        this.createdAT = createdAt;
    }

    public LocalDateTime getCreatedAT() {
        return createdAT;
    }

    public void setCreatedAT(LocalDateTime createdAT) {
        this.createdAT = createdAT;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }


}