package com.yagyasena.serviceImpl;

import java.util.List;
import java.util.UUID;
import com.yagyasena.DTO.JourneyRequestDTO;
import com.yagyasena.DTO.JourneyResponseDTO;
import com.yagyasena.exeptionHandler.JourneyAlreadyActiveException;
import com.yagyasena.exeptionHandler.JourneyNotfoundException;
import com.yagyasena.exeptionHandler.UserNotFoundException;
import com.yagyasena.mapper.JourneyMapper;
import com.yagyasena.repository.JourneyRepo;
import com.yagyasena.repository.UserRepo;
import com.yagyasena.service.JourneyService;
import com.yagyasena.entity.Journey;
import com.yagyasena.entity.JourneyStatus;
import com.yagyasena.entity.User;
import com.yagyasena.exeptionHandler.AccessDeniedException;

public class JourneyServiceImpl implements JourneyService {

    private final JourneyRepo journeyRepo;
    private final JourneyMapper mapper;
    private final UserRepo userRepo;

    public JourneyServiceImpl(JourneyRepo journeyRepo, JourneyMapper mapper, UserRepo userRepo) {
        this.journeyRepo = journeyRepo;
        this.mapper = mapper;
        this.userRepo = userRepo;
    }

    @Override
    public JourneyResponseDTO createJourney(UUID userID, JourneyRequestDTO dto) {
        User user = userRepo.findById(userID).orElseThrow(
                () -> new UserNotFoundException("user not found"));
        if (journeyRepo.existsByUser_UserIDAndStatus(userID, JourneyStatus.ACTIVE)) {
            throw new JourneyAlreadyActiveException("User already has an active journey");
        }

        Journey journey = journeyRepo.save(mapper.toEntity(dto, user));
        return mapper.toResponseDTO(journey);
    }

    @Override
    public JourneyResponseDTO getJourneyById(UUID journeyID, UUID userID) {
        userRepo.findById(userID).orElseThrow(
                () -> new UserNotFoundException("user not found"));
        Journey journey = journeyRepo.findById(journeyID).orElseThrow(
                () -> new JourneyNotfoundException("journey not found"));

        if (!journey.getUser().getUserID().equals(userID)) {
            throw new AccessDeniedException("You cannot access this journey");
        }
        return mapper.toResponseDTO(journey);
    }

    @Override
    public List<JourneyResponseDTO> getUserJourneys(UUID userID) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getUserJourneys'");
    }

    @Override
    public JourneyResponseDTO updateJourney(UUID journeyID, UUID userID, JourneyRequestDTO dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateJourney'");
    }

    @Override
    public JourneyResponseDTO completeJourney(UUID journeyID, UUID userID) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'completeJourney'");
    }

    @Override
    public JourneyResponseDTO cancelJourney(UUID journeyID, UUID userID) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cancelJourney'");
    }

    @Override
    public void deleteJourney(UUID journeyID, UUID userID) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteJourney'");
    }

}
