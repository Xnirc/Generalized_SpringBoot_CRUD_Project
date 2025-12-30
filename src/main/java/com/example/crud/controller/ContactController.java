
package com.example.crud.controller;

import com.example.crud.model.ContactTemplate;
import com.example.crud.service.ContactService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/Contact")
public class ContactController {

    private final ContactService service;

    public ContactController(ContactService service) {
        this.service = service;
    }

    @PostMapping
    public ContactTemplate create(@RequestBody ContactTemplate e) {
        return service.save(e);
    }

    @GetMapping
    public List<ContactTemplate> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public ContactTemplate update(@PathVariable Long id, @RequestBody ContactTemplate e) {
        return service.update(id, e);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
