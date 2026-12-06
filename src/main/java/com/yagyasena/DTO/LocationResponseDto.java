package com.yagyasena.DTO;

import java.time.LocalDateTime;
import java.util.UUID;

public class LocationResponseDto {

    private UUID locationID;
    private UUID journeyID;
    private Double latitude;
    private Double longitude;
    private Double accuracy;
    private LocalDateTime recordedAt;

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

    public Double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(Double accuracy) {
        this.accuracy = accuracy;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(LocalDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }
}
