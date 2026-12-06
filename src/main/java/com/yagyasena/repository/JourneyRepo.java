package com.yagyasena.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yagyasena.entity.Journey;
import com.yagyasena.entity.JourneyStatus;
@Repository 
public interface JourneyRepo extends JpaRepository<Journey, UUID>{
    boolean existsByUser_UserIDAndStatus(UUID userID, JourneyStatus status);
    
    List<Journey> findByUser_UserID(UUID userID);
}
