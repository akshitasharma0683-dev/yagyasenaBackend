package com.yagyasena.DTO;

import java.util.UUID;

public class LocationRequestDto {
    private UUID journeyID;
    private Double longitude;
    private Double latitude;
    private Double accuracy;

    public LocationRequestDto() {
    }

    public LocationRequestDto(UUID journeyID, Double longitude, Double latitude, Double accuracy) {
        this.journeyID = journeyID;
        this.longitude = longitude;
        this.latitude = latitude;
        this.accuracy = accuracy;
    }

    public UUID getJourneyID() {
        return journeyID;
    }

    public void setJourneyID(UUID journeyID) {
        this.journeyID = journeyID;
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

    public Double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(Double accuracy) {
        this.accuracy = accuracy;
    }

}
