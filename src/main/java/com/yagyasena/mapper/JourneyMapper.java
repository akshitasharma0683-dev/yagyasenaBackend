package com.yagyasena.mapper;

import org.springframework.stereotype.Component;

import com.yagyasena.DTO.JourneyRequestDTO;
import com.yagyasena.DTO.JourneyResponseDTO;
import com.yagyasena.entity.*;
@Component 
public class JourneyMapper {
    public Journey toEntity(JourneyRequestDTO dto) {
        Journey journey = new Journey();

        journey.setDestination(dto.getDestination());
        journey.setendTime(dto.getendTime());
        journey.setstartTime(dto.getstartTime());
        return journey;
    }

    public JourneyResponseDTO toResponseDTO(Journey journey) {
        JourneyResponseDTO response = new JourneyResponseDTO();
        response.setDestination(journey.getDestination());
        response.setEndTime(journey.getendTime());
        response.setStartTime(journey.getstartTime());
        response.setJourneyID(journey.getJourneyID());
        response.setStatus(journey.getStatus());

        return response;

    }
}