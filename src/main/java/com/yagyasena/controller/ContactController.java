package com.yagyasena.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.yagyasena.DTO.ContactRequestDto;
import com.yagyasena.DTO.ContactResponseDto;
import com.yagyasena.service.ContactService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    private ContactService contactservice;

    public ContactController(ContactService contactservice) {
        this.contactservice = contactservice;
    }

    @PostMapping
    public ResponseEntity<ContactResponseDto> saveContacts(@Valid @RequestBody ContactRequestDto request,
            @RequestParam UUID userid) {
        ContactResponseDto response = contactservice.saveContacts(request, userid);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContactResponseDto> updateContact(@Valid @RequestBody ContactRequestDto request,
            @RequestParam UUID user, @PathVariable("id") UUID id) {
        ContactResponseDto response = contactservice.updateContact(request, id, user);
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> DeleteContact(@PathVariable("id") UUID cid, @RequestParam UUID userid) {
        contactservice.deleteContact(cid, userid);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

    @GetMapping("/{id}")
    public ResponseEntity<ContactResponseDto> getContactById(@PathVariable("id") UUID cid,
            @RequestParam UUID userid) {
        ContactResponseDto response = contactservice.getContactById(cid, userid);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping 
    public ResponseEntity<List<ContactResponseDto>> getContacts(@RequestParam  UUID userid){
      List<ContactResponseDto> response =  contactservice.getAllContacts(userid);
      return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
