
package com.example.crud.service;

import com.example.crud.model.ContactTemplate;
import com.example.crud.repository.ContactRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ContactService {

    private final ContactRepository repository;

    public ContactService(ContactRepository repository) {
        this.repository = repository;
    }

    public ContactTemplate save(ContactTemplate e) {
        return repository.save(e);
    }

    public List<ContactTemplate> getAll() {
        return repository.findAll();
    }

    public ContactTemplate update(Long id, ContactTemplate e) {
        e.setId(id);
        return repository.save(e);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
