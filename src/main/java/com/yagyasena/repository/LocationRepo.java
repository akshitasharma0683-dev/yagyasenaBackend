
package com.yagyasena.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yagyasena.entity.Location;

public interface LocationRepo extends JpaRepository<Location, UUID> {

    List<Location> findByJourney_JourneyIDOrderByRecordedAtAsc(UUID journeyID);
}
