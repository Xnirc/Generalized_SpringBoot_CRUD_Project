
package com.example.crud.repository;

import com.example.crud.model.ContactTemplate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<ContactTemplate, Long> {
}
