package com.yagyasena.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.yagyasena.DTO.ContactRequestDto;
import com.yagyasena.DTO.ContactResponseDto;
import com.yagyasena.entity.Contact;

@Component 
public class ContactMapper {
    public Contact contactDtoToEntity(ContactRequestDto requestObj){

        Contact contact = new Contact();

        contact.setContactName(requestObj.getContactName());
        contact.setContactNumber(requestObj.getContactNumber());
        contact.setEmail(requestObj.getEmail());
         return contact;
    }

    public ContactResponseDto contactEntityToDto(Contact contact){

        ContactResponseDto responseObj=new ContactResponseDto();
        responseObj.setContactID(contact.getContactID());
        responseObj.setContactName(contact.getContactName());
        responseObj.setContactNumber(contact.getContactNumber());
        responseObj.setEmail(contact.getEmail());
        responseObj.setCreatedAT(contact.getCreatedAT());

        return responseObj;
    }

    public List<ContactResponseDto> contactListToDto(List<Contact> lst) {
        List<ContactResponseDto> responseObj = new ArrayList<>();

        for (Contact element : lst) {
           responseObj.add(contactEntityToDto(element));

        }
        return responseObj;

    }


}
