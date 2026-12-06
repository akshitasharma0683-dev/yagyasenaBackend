package com.yagyasena.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.yagyasena.DTO.JourneyRequestDTO;
import com.yagyasena.DTO.JourneyResponseDTO;
import com.yagyasena.exeptionHandler.JourneyAlreadyActiveException;
import com.yagyasena.exeptionHandler.JourneyNotActiveException;
import com.yagyasena.exeptionHandler.JourneyNotfoundException;
import com.yagyasena.exeptionHandler.UserNotFoundException;
import com.yagyasena.mapper.JourneyMapper;
import com.yagyasena.repository.JourneyRepo;
import com.yagyasena.repository.SosRepo;
import com.yagyasena.repository.UserRepo;
import com.yagyasena.service.JourneyService;
import com.yagyasena.entity.Journey;
import com.yagyasena.entity.JourneyStatus;
import com.yagyasena.entity.SOS;
import com.yagyasena.entity.User;
import com.yagyasena.exeptionHandler.AccessDeniedException;

@Service
public class JourneyServiceImpl implements JourneyService {

    private final JourneyRepo journeyRepo;
    private final JourneyMapper mapper;
    private final UserRepo userRepo;
    private final SosRepo sosRepo;

    public JourneyServiceImpl(JourneyRepo journeyRepo, JourneyMapper mapper, UserRepo userRepo, SosRepo sosRepo) {
        this.journeyRepo = journeyRepo;
        this.mapper = mapper;
        this.userRepo = userRepo;
        this.sosRepo = sosRepo;
    }

    @Override
    public JourneyResponseDTO createJourney(UUID userID, JourneyRequestDTO dto) {
        User user = userRepo.findById(userID).orElseThrow(
                () -> new UserNotFoundException("user not found"));
        if (journeyRepo.existsByUser_UserIDAndStatus(userID, JourneyStatus.ACTIVE)) {
            throw new JourneyAlreadyActiveException("User already has an active journey");
        }

        Journey journey = journeyRepo.save(mapper.toEntity(dto, user));
        journey.setstartTime(LocalDateTime.now());
        journey.setendTime(null);

        Journey savedJourney = journeyRepo.save(journey);
        return mapper.toResponseDTO(savedJourney);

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
        userRepo.findById(userID).orElseThrow(
                () -> new UserNotFoundException("user do not found "));

        List<Journey> jlst = journeyRepo.findByUser_UserID(userID);

        return mapper.toResponseDtoList(jlst);
    }

    @Override
    public JourneyResponseDTO completeJourney(UUID journeyID, UUID userID) {

        userRepo.findById(userID).orElseThrow(
                () -> new UserNotFoundException("user not found "));

        Journey journey = journeyRepo.findById(journeyID).orElseThrow(
                () -> new JourneyNotfoundException("journey not found"));

        if (!journey.getUser().getUserID().equals(userID)) {
            throw new AccessDeniedException("You cannot access this journey");
        }
        if (journey.getStatus() != JourneyStatus.ACTIVE) {
            throw new JourneyNotActiveException("Journey is not active");
        }
        journey.setStatus(JourneyStatus.COMPLETED);
        journey.setendTime(LocalDateTime.now());

        Journey completedJourney = journeyRepo.save(journey);
        return mapper.toResponseDTO(completedJourney);
    }

    @Override
    public JourneyResponseDTO cancelJourney(UUID journeyID, UUID userID) {
        userRepo.findById(userID).orElseThrow(
                () -> new UserNotFoundException("user not found"));

        Journey journey = journeyRepo.findById(journeyID).orElseThrow(
                () -> new JourneyNotfoundException("journey not found"));

        if (!journey.getUser().getUserID().equals(userID)) {
            throw new AccessDeniedException("You cannot access this journey");
        }

        if (journey.getStatus() != JourneyStatus.ACTIVE) {
            throw new JourneyNotActiveException("Journey Not active");
        }

        journey.setStatus(JourneyStatus.CANCELLED);
        journey.setendTime(LocalDateTime.now());

        Journey savedJourney = journeyRepo.save(journey);

        return mapper.toResponseDTO(savedJourney);

    }
@Transactional 
    @Override
    public void deleteJourney(UUID journeyID, UUID userID) {
        userRepo.findById(userID).orElseThrow(
                () -> new UserNotFoundException("user not found"));

        Journey journey = journeyRepo.findById(journeyID).orElseThrow(
                () -> new JourneyNotfoundException("Journey Not Found"));

        if (!journey.getUser().getUserID().equals(userID)) {
            throw new AccessDeniedException("You cannot delete this journey");
        }
        if (journey.getStatus() == JourneyStatus.ACTIVE) {
            throw new JourneyAlreadyActiveException("Compelte or cancel jouney before deleting");
        }
        for (SOS sos : journey.getSos()) {
            sos.setJourney(null);
        }

        sosRepo.saveAll(journey.getSos());

        journeyRepo.delete(journey);

    }

}
