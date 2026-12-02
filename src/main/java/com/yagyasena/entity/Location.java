package com.yagyasena.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID locationID;
    @ManyToOne
    @JoinColumn(name = "journey")
    private Journey journey;
    private Double longitude;
    private Double latitude;
    private LocalDateTime recordedAT;
    private Double accuracy;

    public Location() {
    }

    public Location(Journey journey, Double longitude, Double latitude, LocalDateTime recordedAT, Double accuracy) {
        this.journey = journey;
        this.longitude = longitude;
        this.latitude = latitude;
        this.recordedAT = recordedAT;
        this.accuracy = accuracy;
    }

    public UUID getlocationID() {
        return locationID;
    }

    public void setlocationID(UUID locationID) {
        this.locationID = locationID;
    }

    public Journey getJourney() {
        return journey;
    }

    public void setJourney(Journey journey) {
        this.journey = journey;
    }

    public Double getlongitude() {
        return longitude;
    }

    public void setlongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public LocalDateTime getRecordedAT() {
        return recordedAT;
    }

    public void setRecordedAT(LocalDateTime recordedAT) {
        this.recordedAT = recordedAT;
    }

    public Double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(Double accuracy) {
        this.accuracy = accuracy;
    }

}
