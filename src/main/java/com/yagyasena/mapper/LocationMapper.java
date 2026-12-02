package com.yagyasena.mapper;

import org.springframework.stereotype.Component;

import com.yagyasena.DTO.LocationRequestDto;
import com.yagyasena.DTO.LocationResponseDto;
import com.yagyasena.entity.Journey;
import com.yagyasena.entity.Location;

@Component
public class LocationMapper {
    public Location toEntity(LocationRequestDto dto, Journey journey) {
        Location location = new Location();
        location.setAccuracy(dto.getAccuracy());
        location.setJourney(journey);
        location.setLatitude(dto.getLatitude());
        location.setlongitude(dto.getlongitude());

        return location;

    }

    public LocationResponseDto toResponseDto(Location location) {
        LocationResponseDto response = new LocationResponseDto();

        response.setAccuracy(location.getAccuracy());
        response.setJourneyID(location.getJourney().getJourneyID());
        response.setLocationID(location.getlocationID());
        response.setLatitude(location.getLatitude());
        response.setLongitude(location.getlongitude());
        response.setRecordedAT(location.getRecordedAT());

        return response;
    }
}
