
package com.yagyasena.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.yagyasena.DTO.SOSRequestDto;
import com.yagyasena.DTO.SOSResponseDto;
import com.yagyasena.entity.Journey;
import com.yagyasena.entity.SOS;
import com.yagyasena.entity.User;
import com.yagyasena.exeptionHandler.AccessDeniedException;
import com.yagyasena.exeptionHandler.JourneyNotfoundException;
import com.yagyasena.exeptionHandler.UserNotFoundException;
import com.yagyasena.mapper.SOSMapper;
import com.yagyasena.repository.JourneyRepo;
import com.yagyasena.repository.SOSRepo;
import com.yagyasena.repository.UserRepo;
import com.yagyasena.service.SOSService;

@Service
public class SOSServiceImpl implements SOSService {

    private final SOSRepo sosRepo;
    private final UserRepo userRepo;
    private final JourneyRepo journeyRepo;
    private final SOSMapper sosMapper;

    public SOSServiceImpl(
            SOSRepo sosRepo,
            UserRepo userRepo,
            JourneyRepo journeyRepo,
            SOSMapper sosMapper) {

        this.sosRepo = sosRepo;
        this.userRepo = userRepo;
        this.journeyRepo = journeyRepo;
        this.sosMapper = sosMapper;
    }

    @Override
    @Transactional
    public SOSResponseDto triggerSOS(UUID userID, SOSRequestDto dto) {

        User user = userRepo.findById(userID)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        Journey journey = null;

        if (dto.getJourneyID() != null) {

            journey = journeyRepo.findById(dto.getJourneyID())
                    .orElseThrow(() -> new JourneyNotfoundException("Journey not found"));

            if (!journey.getUser().getUserID().equals(userID)) {
                throw new AccessDeniedException("Access denied");
            }
        }

        SOS sos = sosMapper.toEntity(dto, user, journey);

        SOS savedSOS = sosRepo.save(sos);

        return sosMapper.toDto(savedSOS);
    }

    @Override
    @Transactional(readOnly = true)
    public SOSResponseDto getSOSByID(UUID sosID, UUID userID) {

        SOS sos = sosRepo.findById(sosID)
                .orElseThrow(() -> new RuntimeException("SOS record not found"));

        if (!sos.getUser().getUserID().equals(userID)) {
            throw new AccessDeniedException("Access denied");
        }

        return sosMapper.toDto(sos);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SOSResponseDto> getUserSOS(UUID userID) {

        if (!userRepo.existsById(userID)) {
            throw new UserNotFoundException("User not found");
        }

        return sosRepo
                .findByUser_UserIDOrderByTriggeredAtDesc(userID)
                .stream()
                .map(sosMapper::toDto)
                .toList();
    }
}
