package com.example.sub2Lavi.model;

import jakarta.persistence.*;

@Entity
@Table(name="pacienti")
public class Pacient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nume;
    private String email;
    public Pacient(){}

    public Pacient(Long id, String nume, String email) {
        this.id = id;
        this.nume = nume;
        this.email = email;
    }

    public Pacient(String nume, String email) {
        this.nume = nume;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
