package com.yagyasena.service;

import java.util.List;
import java.util.UUID;

import com.yagyasena.DTO.SOSRequestDto;
import com.yagyasena.DTO.SOSResponseDto;

public interface SOSService {

    SOSResponseDto triggerSOS(UUID userID, SOSRequestDto dto);

    SOSResponseDto getSOSByID(UUID sosID, UUID userID);

    List<SOSResponseDto> getUserSOS(UUID userID);
}
