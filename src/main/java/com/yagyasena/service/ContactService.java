package com.yagyasena.service;

import java.util.List;
import java.util.UUID;

import com.yagyasena.DTO.ContactRequestDto;
import com.yagyasena.DTO.ContactResponseDto;

public interface ContactService {
    ContactResponseDto saveContacts(ContactRequestDto request, UUID userid);

    ContactResponseDto updateContact(ContactRequestDto request, UUID cid, UUID userid);

    void deleteContact(UUID cid, UUID userid);

    ContactResponseDto getContactById(UUID cid, UUID userid);

    
    List<ContactResponseDto> getAllContacts(UUID userid);

}
