package com.yagyasena.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity 
public class SOS {
    @Id 
    @GeneratedValue (strategy = GenerationType.UUID)
    private UUID SosID;
    @ManyToOne 
    @JoinColumn (name="user")
    private User user;
    @ManyToOne 
    @JoinColumn (name="journey" )
    private Journey journey;
   
    private Double latitute;
    private Double longitute;
    private LocalDateTime triggeredAt;
    @Enumerated (EnumType.STRING)
    private SOSStatus Status = SOSStatus.TRIGGERED;



     public SOS() {
    }

     public SOS(User user, Journey journey, Double latitute, Double longitute, LocalDateTime triggeredAt) {
        this.user = user;
        this.journey = journey;
        this.latitute = latitute;
        this.longitute = longitute;
        this.triggeredAt = triggeredAt;
     }

     public UUID getSosID() {
         return SosID;
     }

     public void setSosID(UUID sosID) {
         SosID = sosID;
     }

     public User getuser() {
         return user;
     }

     public void setuser(User user) {
         this.user = user;
     }

     public Journey getjourney() {
         return journey;
     }

     public void setjourney(Journey journey) {
         this.journey = journey;
     }

     public Double getLatitute() {
         return latitute;
     }

     public void setLatitute(Double latitute) {
         this.latitute = latitute;
     }

     public Double getLongitute() {
         return longitute;
     }

     public void setLongitute(Double longitute) {
         this.longitute = longitute;
     }

     public LocalDateTime getTriggeredAt() {
         return triggeredAt;
     }

     public void setTriggeredAt(LocalDateTime triggeredAt) {
         this.triggeredAt = triggeredAt;
     }

     public SOSStatus getStatus() {
         return Status;
     }

     public void setStatus(SOSStatus status) {
         Status = status;
     }

     
    
    
}
