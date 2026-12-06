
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
import jakarta.persistence.PrePersist;

@Entity
public class SOS {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID sosID;

    @ManyToOne
    @JoinColumn(name = "userid", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "journey", nullable = true)
    private Journey journey;

    private Double latitude;
    private Double longitude;
    private LocalDateTime triggeredAt;

    @Enumerated(EnumType.STRING)
    private SOSStatus status = SOSStatus.TRIGGERED;

    public SOS() {
    }

    public SOS(User user, Journey journey, Double latitude, Double longitude) {
        this.user = user;
        this.journey = journey;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    @PrePersist
    public void onCreate() {
        if (triggeredAt == null) {
            triggeredAt = LocalDateTime.now();
        }
    }

    public UUID getSosID() {
        return sosID;
    }

    public void setSosID(UUID sosID) {
        this.sosID = sosID;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Journey getJourney() {
        return journey;
    }

    public void setJourney(Journey journey) {
        this.journey = journey;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public LocalDateTime getTriggeredAt() {
        return triggeredAt;
    }

    public void setTriggeredAt(LocalDateTime triggeredAt) {
        this.triggeredAt = triggeredAt;
    }

    public SOSStatus getStatus() {
        return status;
    }

    public void setStatus(SOSStatus status) {
        this.status = status;
    }
}
