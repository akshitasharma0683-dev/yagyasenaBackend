package com.yagyasena.service;

import java.util.List;
import java.util.UUID;

import com.yagyasena.DTO.LocationRequestDto;
import com.yagyasena.DTO.LocationResponseDto;

public interface LocationService {

    LocationResponseDto saveLocation(
            UUID journeyID, UUID userID, LocationRequestDto dto);

    List<LocationResponseDto> getJourneyLocations(
            UUID journeyID, UUID userID);
}
