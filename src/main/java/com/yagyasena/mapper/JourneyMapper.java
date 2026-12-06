package com.yagyasena.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.yagyasena.DTO.JourneyRequestDTO;
import com.yagyasena.DTO.JourneyResponseDTO;
import com.yagyasena.entity.*;
@Component 
public class JourneyMapper {
    public Journey toEntity(JourneyRequestDTO dto, User user) {
        Journey journey = new Journey();

        journey.setDestination(dto.getDestination());
        journey.setendTime(dto.getendTime());
        journey.setstartTime(dto.getstartTime());
        journey.setUser(user);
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

    public List<JourneyResponseDTO> toResponseDtoList(List<Journey> jlst) {
     
        List<JourneyResponseDTO> responselst = new ArrayList<>();
        for (Journey  i : jlst) {
           
           responselst.add( toResponseDTO(i));
        }
        return responselst;
    }
}