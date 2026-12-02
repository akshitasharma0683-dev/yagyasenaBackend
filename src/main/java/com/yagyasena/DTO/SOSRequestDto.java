
package com.yagyasena.DTO;

import java.util.UUID;

public class SOSRequestDto {

    private UUID journeyID;
    private Double latitude;
    private Double longitude;

    public SOSRequestDto() {
    }

    public SOSRequestDto(UUID journeyID, Double latitude, Double longitude) {
        this.journeyID = journeyID;
        this.latitude = latitude;
        this.longitude = longitude;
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
}
