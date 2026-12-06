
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

        location.setJourney(journey);
        location.setLatitude(dto.getLatitude());
        location.setLongitude(dto.getLongitude());
        location.setAccuracy(dto.getAccuracy());

        return location;
    }

    public LocationResponseDto toDto(Location location) {

        LocationResponseDto response = new LocationResponseDto();

        response.setLocationID(location.getLocationID());
        response.setJourneyID(location.getJourney().getJourneyID());
        response.setLatitude(location.getLatitude());
        response.setLongitude(location.getLongitude());
        response.setAccuracy(location.getAccuracy());
        response.setRecordedAt(location.getRecordedAt());

        return response;
    }
}
