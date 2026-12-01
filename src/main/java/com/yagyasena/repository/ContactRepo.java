package com.yagyasena.repository;


import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yagyasena.entity.Contact;
@Repository 
public interface ContactRepo extends JpaRepository<Contact, UUID> {
    List<Contact> findByUser_UserID(UUID userID);    
}
