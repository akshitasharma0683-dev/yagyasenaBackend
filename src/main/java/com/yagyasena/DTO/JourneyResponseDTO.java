package com.yagyasena.DTO;

import java.time.LocalDateTime;
import java.util.UUID;

import com.yagyasena.entity.JourneyStatus;

public class JourneyResponseDTO {
    private UUID journeyID;
    private String destination;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private JourneyStatus status;

    public JourneyResponseDTO() {
    }

    public JourneyResponseDTO(UUID journeyID, String destination, LocalDateTime startTime, LocalDateTime endTime,
            JourneyStatus status) {
        this.journeyID = journeyID;
        this.destination = destination;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }

    public UUID getJourneyID() {
        return journeyID;
    }

    public void setJourneyID(UUID journeyID) {
        this.journeyID = journeyID;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public JourneyStatus getStatus() {
        return status;
    }

    public void setStatus(JourneyStatus status) {
        this.status = status;
    }

}
