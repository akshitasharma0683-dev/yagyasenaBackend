package com.yagyasena.DTO;

import java.time.LocalDateTime;
import java.util.UUID;

import com.yagyasena.entity.SOSStatus;

public class SOSResponseDto {
    private UUID sosID;
    private UUID journeyID;
    private Double latitude;
    private Double longitude;
    private LocalDateTime triggeredAt;
    private SOSStatus status;

    public SOSResponseDto() {
    }

    public SOSResponseDto(UUID sosID, UUID journeyID, Double latitude, Double longitude, LocalDateTime triggeredAt,
            SOSStatus status) {
        this.sosID = sosID;
        this.journeyID = journeyID;
        this.latitude = latitude;
        this.longitude = longitude;
        this.triggeredAt = triggeredAt;
        this.status = status;
    }

    public UUID getSosID() {
        return sosID;
    }

    public void setSosID(UUID sosID) {
        this.sosID = sosID;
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
