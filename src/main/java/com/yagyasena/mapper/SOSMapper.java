
package com.yagyasena.mapper;

import org.springframework.stereotype.Component;

import com.yagyasena.DTO.SOSRequestDto;
import com.yagyasena.DTO.SOSResponseDto;
import com.yagyasena.entity.Journey;
import com.yagyasena.entity.SOS;
import com.yagyasena.entity.User;

@Component
public class SOSMapper {

    public SOS toEntity(SOSRequestDto dto, User user, Journey journey) {

        SOS sos = new SOS();

        sos.setUser(user);
        sos.setJourney(journey);
        sos.setLatitude(dto.getLatitude());
        sos.setLongitude(dto.getLongitude());

        return sos;
    }

    public SOSResponseDto toDto(SOS sos) {

        SOSResponseDto response = new SOSResponseDto();

        response.setSosID(sos.getSosID());

        if (sos.getJourney() != null) {
            response.setJourneyID(sos.getJourney().getJourneyID());
        }

        response.setLatitude(sos.getLatitude());
        response.setLongitude(sos.getLongitude());
        response.setTriggeredAt(sos.getTriggeredAt());
        response.setStatus(sos.getStatus());

        return response;
    }
}
