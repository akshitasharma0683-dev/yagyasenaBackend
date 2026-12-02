package com.yagyasena.DTO;

import com.yagyasena.entity.Journey;

public class SOSRequestDto {
    private Journey journalId;

    private Double latitute;
    private Double longitute;

    public SOSRequestDto() {
    }

    public SOSRequestDto(Journey journalId, Double latitute, Double longitute) {
        this.journalId = journalId;
        this.latitute = latitute;
        this.longitute = longitute;
    }

    public Journey getJournalId() {
        return journalId;
    }

    public void setJournalId(Journey journalId) {
        this.journalId = journalId;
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

}
