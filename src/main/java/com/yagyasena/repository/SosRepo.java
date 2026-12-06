package com.yagyasena.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yagyasena.entity.SOS;
@Repository 
public interface SosRepo extends JpaRepository<SOS, UUID> {
    
}
