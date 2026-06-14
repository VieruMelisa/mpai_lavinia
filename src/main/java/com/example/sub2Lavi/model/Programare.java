package com.example.sub2Lavi.model;

import jakarta.persistence.*;

@Entity
@Table(name="programari")
public class Programare {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String dataSiOra;
    private String motiv;
    @Enumerated
    private StareProgramare stareProgramare;
    @ManyToOne
    @JoinColumn(name="medic_id")
    private Medic medic;
    @ManyToOne
    @JoinColumn(name="pacient_id")
    private Pacient pacient;

    public Programare(){}

    public Programare(Long id, String dataSiOra, String motiv, StareProgramare stareProgramare, Medic medic, Pacient pacient) {
        this.id = id;
        this.dataSiOra = dataSiOra;
        this.motiv = motiv;
        this.stareProgramare = stareProgramare;
        this.medic = medic;
        this.pacient = pacient;
    }

    public Programare(String dataSiOra, String motiv, StareProgramare stareProgramare, Medic medic, Pacient pacient) {
        this.dataSiOra = dataSiOra;
        this.motiv = motiv;
        this.stareProgramare = stareProgramare;
        this.medic = medic;
        this.pacient = pacient;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDataSiOra() {
        return dataSiOra;
    }

    public void setDataSiOra(String dataSiOra) {
        this.dataSiOra = dataSiOra;
    }

    public String getMotiv() {
        return motiv;
    }

    public void setMotiv(String motiv) {
        this.motiv = motiv;
    }

    public StareProgramare getStareProgramare() {
        return stareProgramare;
    }

    public void setStareProgramare(StareProgramare stareProgramare) {
        this.stareProgramare = stareProgramare;
    }

    public Medic getMedic() {
        return medic;
    }

    public void setMedic(Medic medic) {
        this.medic = medic;
    }

    public Pacient getPacient() {
        return pacient;
    }

    public void setPacient(Pacient pacient) {
        this.pacient = pacient;
    }
}
