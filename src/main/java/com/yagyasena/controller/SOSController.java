
package com.yagyasena.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.yagyasena.DTO.SOSRequestDto;
import com.yagyasena.DTO.SOSResponseDto;
import com.yagyasena.service.SOSService;

@RestController
@RequestMapping("/sos")
public class SOSController {

    private final SOSService sosService;

    public SOSController(SOSService sosService) {
        this.sosService = sosService;
    }

    @PostMapping
    public ResponseEntity<SOSResponseDto> triggerSOS(
            @RequestParam UUID userID,
            @Valid @RequestBody SOSRequestDto dto) {

        SOSResponseDto response = sosService.triggerSOS(userID, dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{sosID}")
    public ResponseEntity<SOSResponseDto> getSOSByID(
            @PathVariable UUID sosID,
            @RequestParam UUID userID) {

        SOSResponseDto response = sosService.getSOSByID(sosID, userID);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<SOSResponseDto>> getUserSOS(
            @RequestParam UUID userID) {

        List<SOSResponseDto> response = sosService.getUserSOS(userID);

        return ResponseEntity.ok(response);
    }
}
