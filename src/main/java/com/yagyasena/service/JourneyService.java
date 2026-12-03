package com.yagyasena.service;

import java.util.List;
import java.util.UUID;
import com.yagyasena.DTO.JourneyRequestDTO;
import com.yagyasena.DTO.JourneyResponseDTO;

public interface JourneyService {

    JourneyResponseDTO createJourney(UUID userID, JourneyRequestDTO dto);

    JourneyResponseDTO getJourneyById(UUID journeyID, UUID userID);

    List<JourneyResponseDTO> getUserJourneys(UUID userID);

    JourneyResponseDTO updateJourney(UUID journeyID, UUID userID, JourneyRequestDTO dto);

    JourneyResponseDTO completeJourney(UUID journeyID, UUID userID);

    JourneyResponseDTO cancelJourney(UUID journeyID, UUID userID);

    void deleteJourney(UUID journeyID, UUID userID);
}
