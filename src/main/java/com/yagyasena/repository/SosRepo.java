package com.yagyasena.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yagyasena.entity.SOS;

public interface SOSRepo extends JpaRepository<SOS, UUID> {

    List<SOS> findByUser_UserIDOrderByTriggeredAtDesc(UUID userID);
}
