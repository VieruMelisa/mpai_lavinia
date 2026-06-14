package com.example.sub2Lavi.response;

public class MedicResponse {
    private Long id;
    private String nume;
    private String specializare;

    public MedicResponse(){}

    public MedicResponse(Long id, String nume, String specializare) {
        this.id = id;
        this.nume = nume;
        this.specializare = specializare;
    }

    public MedicResponse(String nume, String specializare) {
        this.nume = nume;
        this.specializare = specializare;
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

    public String getSpecializare() {
        return specializare;
    }

    public void setSpecializare(String specializare) {
        this.specializare = specializare;
    }
}
