package com.yagyasena.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
@Entity 
public class Journey {
    @Id 
    @GeneratedValue (strategy = GenerationType.UUID)
    private UUID journeyID;
    @ManyToOne 
    @JoinColumn (name = "userid")
    private User user;
    private String destination;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    @Enumerated (EnumType.STRING)
    private JourneyStatus status =JourneyStatus.ACTIVE;

    @OneToMany(mappedBy = "journey", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE) 
    private List<Location> location = new ArrayList<>(); 
    @OneToMany(mappedBy = "journey", fetch = FetchType.LAZY) 

    private List<SOS> sos = new ArrayList<>();
    public Journey() {
    }
    public Journey(User user, String destination, LocalDateTime startTime, LocalDateTime endTime, JourneyStatus status,
            List<Location> location, List<SOS> sos) {
        this.user = user;
        this.destination = destination;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.location = location;
        this.sos = sos;
    }
    public UUID getJourneyID() {
        return journeyID;
    }
    public void setJourneyID(UUID journeyID) {
        this.journeyID = journeyID;
    }
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
    public String getDestination() {
        return destination;
    }
    public void setDestination(String destination) {
        this.destination = destination;
    }
    public LocalDateTime getstartTime() {
        return startTime;
    }
    public void setstartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }
    public LocalDateTime getendTime() {
        return endTime;
    }
    public void setendTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }
    public JourneyStatus getStatus() {
        return status;
    }
    public void setStatus(JourneyStatus status) {
        this.status = status;
    }
    public List<Location> getLocation() {
        return location;
    }
    public void setLocation(List<Location> location) {
        this.location = location;
    }
    public List<SOS> getSos() {
        return sos;
    }
    public void setSos(List<SOS> sos) {
        this.sos = sos;
    }

   

}
