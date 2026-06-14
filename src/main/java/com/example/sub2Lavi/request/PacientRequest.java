package com.example.sub2Lavi.request;

public class PacientRequest {
    private String nume;
    private String email;
    public PacientRequest(){}

    public PacientRequest(String nume, String email) {
        this.nume = nume;
        this.email = email;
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
