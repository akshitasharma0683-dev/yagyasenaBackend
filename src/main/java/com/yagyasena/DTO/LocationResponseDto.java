package com.yagyasena.DTO;

import java.time.LocalDateTime;
import java.util.UUID;

public class LocationResponseDto {
    private UUID locationID;
    private UUID journeyID;
    private Double longitude;
    private Double latitude;
    private LocalDateTime recordedAT;
    private Double accuracy;

    public LocationResponseDto() {
    }

    public LocationResponseDto(UUID locationID, UUID journeyID, Double longitude, Double latitude,
            LocalDateTime recordedAT, Double accuracy) {
        this.locationID = locationID;
        this.journeyID = journeyID;
        this.longitude = longitude;
        this.latitude = latitude;
        this.recordedAT = recordedAT;
        this.accuracy = accuracy;
    }

    public UUID getLocationID() {
        return locationID;
    }

    public void setLocationID(UUID locationID) {
        this.locationID = locationID;
    }

    public UUID getJourneyID() {
        return journeyID;
    }

    public void setJourneyID(UUID journeyID) {
        this.journeyID = journeyID;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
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
