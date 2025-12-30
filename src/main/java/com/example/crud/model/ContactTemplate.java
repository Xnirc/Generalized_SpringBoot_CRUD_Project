
package com.example.crud.model;

import jakarta.persistence.*;

@Entity
public class ContactTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String contact1;
    private String contact2;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getContact1() { return contact1; }
    public void setContact1(String contact1) { this.contact1 = contact1; }

    public String getContact2() { return contact2; }
    public void setContact2(String contact2) { this.contact2 = contact2; }
}
