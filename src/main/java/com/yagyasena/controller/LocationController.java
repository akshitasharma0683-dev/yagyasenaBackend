package com.yagyasena.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.yagyasena.DTO.LocationRequestDto;
import com.yagyasena.DTO.LocationResponseDto;
import com.yagyasena.service.LocationService;

@RestController
@RequestMapping("/journey/{journeyID}/locations")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping
    public ResponseEntity<LocationResponseDto> saveLocation(
            @PathVariable UUID journeyID,
            @RequestParam UUID userID,
            @Valid @RequestBody LocationRequestDto dto) {

        LocationResponseDto response = locationService.saveLocation(journeyID, userID, dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<LocationResponseDto>> getJourneyLocations(
            @PathVariable UUID journeyID,
            @RequestParam UUID userID) {

        List<LocationResponseDto> response = locationService.getJourneyLocations(journeyID, userID);

        return ResponseEntity.ok(response);
    }
}
