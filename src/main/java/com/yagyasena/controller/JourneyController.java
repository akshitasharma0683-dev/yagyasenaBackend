package com.yagyasena.controller;

import java.util.UUID;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.yagyasena.DTO.JourneyRequestDTO;
import com.yagyasena.DTO.JourneyResponseDTO;
import com.yagyasena.service.JourneyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/journey")
public class JourneyController {
    private final JourneyService journeyService;

    public JourneyController(JourneyService journeyService) {
        this.journeyService = journeyService;
    }

    @PostMapping
    public ResponseEntity<JourneyResponseDTO> CreateJourney(@RequestParam UUID userId,
            @Valid @RequestBody JourneyRequestDTO dto) {

        JourneyResponseDTO response = journeyService.createJourney(userId, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{journeyID}")
    public ResponseEntity<JourneyResponseDTO> getJourneyByID(@RequestParam UUID userId,@PathVariable UUID journeyID){

       JourneyResponseDTO response = journeyService.getJourneyById(journeyID, userId);
       return ResponseEntity.ok(response);
    }

    @GetMapping 
    public ResponseEntity<List<JourneyResponseDTO>> getAllJourneys(@RequestParam UUID userId){
       List<JourneyResponseDTO> response = journeyService.getUserJourneys(userId);
       return ResponseEntity.ok(response);
       
    }

    @PatchMapping("/{journeyID}/complete")
    public ResponseEntity<JourneyResponseDTO> completeJourney(@PathVariable UUID journeyID, @RequestParam UUID userId){

       JourneyResponseDTO response = journeyService.completeJourney(journeyID, userId);
       return ResponseEntity.ok(response);

    }

@PatchMapping("/{journeyID}/cancel")
    public ResponseEntity<JourneyResponseDTO> cancelJourney(@PathVariable UUID journeyID, @RequestParam UUID userId) {

        JourneyResponseDTO response = journeyService.cancelJourney(journeyID, userId);
        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{journeyID}")
    public ResponseEntity<Void> deleteJourney(@PathVariable UUID journeyID , @RequestParam UUID userId){
        journeyService.deleteJourney(journeyID, userId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}