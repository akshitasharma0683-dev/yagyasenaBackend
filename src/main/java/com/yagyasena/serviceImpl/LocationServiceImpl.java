package com.yagyasena.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.yagyasena.DTO.LocationRequestDto;
import com.yagyasena.DTO.LocationResponseDto;
import com.yagyasena.entity.Journey;
import com.yagyasena.entity.Location;
import com.yagyasena.entity.JourneyStatus;
import com.yagyasena.exeptionHandler.AccessDeniedException;
import com.yagyasena.exeptionHandler.JourneyNotActiveException;
import com.yagyasena.exeptionHandler.JourneyNotfoundException;
import com.yagyasena.mapper.LocationMapper;
import com.yagyasena.repository.JourneyRepo;
import com.yagyasena.repository.LocationRepo;
import com.yagyasena.service.LocationService;

@Service
public class LocationServiceImpl implements LocationService {

    private final LocationRepo locationRepo;
    private final JourneyRepo journeyRepo;
    private final LocationMapper locationMapper;

    public LocationServiceImpl(
            LocationRepo locationRepo,
            JourneyRepo journeyRepo,
            LocationMapper locationMapper) {

        this.locationRepo = locationRepo;
        this.journeyRepo = journeyRepo;
        this.locationMapper = locationMapper;
    }

    @Override
    @Transactional
    public LocationResponseDto saveLocation(
            UUID journeyID, UUID userID, LocationRequestDto dto) {

        Journey journey = journeyRepo.findById(journeyID)
                .orElseThrow(() -> new JourneyNotfoundException("Journey not found"));

        if (!journey.getUser().getUserID().equals(userID)) {
            throw new AccessDeniedException("Access denied");
        }

        if (journey.getStatus() != JourneyStatus.ACTIVE) {
            throw new JourneyNotActiveException(
                    "Location can only be added to an active journey");
        }

        Location location = locationMapper.toEntity(dto, journey);

        Location savedLocation = locationRepo.save(location);

        return locationMapper.toDto(savedLocation);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LocationResponseDto> getJourneyLocations(
            UUID journeyID, UUID userID) {

        Journey journey = journeyRepo.findById(journeyID)
                .orElseThrow(() -> new JourneyNotfoundException("Journey not found"));

        if (!journey.getUser().getUserID().equals(userID)) {
            throw new AccessDeniedException("Access denied");
        }

        return locationRepo
                .findByJourney_JourneyIDOrderByRecordedAtAsc(journeyID)
                .stream()
                .map(locationMapper::toDto)
                .toList();
    }
}
