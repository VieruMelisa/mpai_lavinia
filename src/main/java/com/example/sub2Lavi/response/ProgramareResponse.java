package com.example.sub2Lavi.response;

import com.example.sub2Lavi.model.Medic;
import com.example.sub2Lavi.model.Pacient;
import com.example.sub2Lavi.model.StareProgramare;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class ProgramareResponse {
    private Long id;
    private String dataSiOra;
    private String motiv;
    private StareProgramare stareProgramare;
    private String numeMedic;
    private String numePacient;

    public ProgramareResponse(){}

    public ProgramareResponse(Long id, String dataSiOra, String motiv, StareProgramare stareProgramare, String numeMedic, String numePacient) {
        this.id = id;
        this.dataSiOra = dataSiOra;
        this.motiv = motiv;
        this.stareProgramare = stareProgramare;
        this.numeMedic = numeMedic;
        this.numePacient = numePacient;
    }

    public ProgramareResponse(String dataSiOra, String motiv, StareProgramare stareProgramare, String numeMedic, String numePacient) {
        this.dataSiOra = dataSiOra;
        this.motiv = motiv;
        this.stareProgramare = stareProgramare;
        this.numeMedic = numeMedic;
        this.numePacient = numePacient;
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

    public String getNumeMedic() {
        return numeMedic;
    }

    public void setNumeMedic(String numeMedic) {
        this.numeMedic = numeMedic;
    }

    public String getNumePacient() {
        return numePacient;
    }

    public void setNumePacient(String numePacient) {
        this.numePacient = numePacient;
    }
}
