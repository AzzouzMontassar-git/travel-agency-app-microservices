package com.example.contactservice.service.Impl;


import com.example.contactservice.Entities.Contact;
import com.example.contactservice.repository.ContactRepository;
import com.example.contactservice.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactServiceImpl implements ContactService {

    @Autowired
    private ContactRepository repository;

    @Override
    public List<Contact> getAllContacts() {
        return repository.findAll();
    }

    @Override
    public Contact getContactById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Contact non trouvé"));
    }

    @Override
    public Contact createContact(Contact contact) {
        return repository.save(contact);
    }

    @Override
    public Contact updateContact(Long id, Contact contact) {
        Contact existing = getContactById(id);
        existing.setNom(contact.getNom());
        existing.setEmail(contact.getEmail());
        existing.setMessage(contact.getMessage());
        return repository.save(existing);
    }

    @Override
    public void deleteContact(Long id) {
        repository.deleteById(id);
    }
}
