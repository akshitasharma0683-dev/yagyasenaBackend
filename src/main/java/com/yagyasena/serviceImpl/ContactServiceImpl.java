package com.yagyasena.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.yagyasena.DTO.ContactRequestDto;
import com.yagyasena.DTO.ContactResponseDto;
import com.yagyasena.entity.Contact;
import com.yagyasena.entity.User;
import com.yagyasena.exeptionHandler.ContactNotFoundException;
import com.yagyasena.exeptionHandler.UserNotFoundException;
import com.yagyasena.mapper.ContactMapper;
import com.yagyasena.repository.ContactRepo;
import com.yagyasena.repository.UserRepo;
import com.yagyasena.service.*;

@Service
public class ContactServiceImpl implements ContactService {

    private final ContactRepo contactRepo;
    private final ContactMapper mapper;
    private final UserRepo userRepo;

    public ContactServiceImpl(ContactRepo contactRepo, ContactMapper mapper, UserRepo userRepo) {
        this.contactRepo = contactRepo;
        this.mapper = mapper;
        this.userRepo = userRepo;
    }

    @Override
    public ContactResponseDto saveContacts(ContactRequestDto request, UUID userid) {
        Contact contact = mapper.contactDtoToEntity(request);
        User user = userRepo.findById(userid).orElseThrow(
                () -> new UserNotFoundException("user not found  "));
        contact.setUser(user);
        Contact response = contactRepo.save(contact);
        return mapper.contactEntityToDto(response);
    }

    @Override
    public ContactResponseDto updateContact(ContactRequestDto request, UUID cid, UUID userid) {

        Contact existingContact = contactRepo.findById(cid)
                .orElseThrow(() -> new ContactNotFoundException("Contact not found"));

        User user = userRepo.findById(userid)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if (!user.getUserID().equals(existingContact.getUser().getUserID())) {
            throw new ContactNotFoundException("Contact not found");
        }

        // Update with values submitted by the user
        existingContact.setContactName(request.getContactName());
        existingContact.setContactNumber(request.getContactNumber());
        existingContact.setEmail(request.getEmail());

        Contact updatedContact = contactRepo.save(existingContact);

        return mapper.contactEntityToDto(updatedContact);

    }

    @Override
    public void deleteContact(UUID cid, UUID userid) {
        Contact contact = contactRepo.findById(cid).orElseThrow(
                () -> new ContactNotFoundException("contact with id " + cid + "not found"));

        User user = userRepo.findById(userid).orElseThrow(
                () -> new UserNotFoundException("user not found "));

        if (!contact.getUser().getUserID().equals(user.getUserID())) {
            throw new ContactNotFoundException("contact with id " + cid + "not found");
        }

        contactRepo.delete(contact);
    }

    @Override
    public ContactResponseDto getContactById(UUID cid, UUID userid) {
        Contact contact = contactRepo.findById(cid).orElseThrow(
                () -> new ContactNotFoundException("contact with id " + cid + "not found"));

        User user = userRepo.findById(userid).orElseThrow(
                () -> new UserNotFoundException("user not found "));
        if (!contact.getUser().getUserID().equals(user.getUserID())) {
            throw new ContactNotFoundException("contact with id " + cid + "not found");
        }

        return mapper.contactEntityToDto(contact);
    }

    @Override
    public List<ContactResponseDto> getAllContacts(UUID userid) {
        User user = userRepo.findById(userid).orElseThrow(
                () -> new UserNotFoundException("User not found"));
        List<Contact> lst = contactRepo.findByUserID_UserID(userid);

        return mapper.contactListToDto(lst);

    }

}
