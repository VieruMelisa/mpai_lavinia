package com.example.sub2Lavi.request;

import com.example.sub2Lavi.model.Medic;
import com.example.sub2Lavi.model.Pacient;
import com.example.sub2Lavi.model.StareProgramare;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class ProgramareRequest {
    private String dataSiOra;
    private String motiv;
    private Long medicId;
    private Long pacientId;

    public ProgramareRequest(){}

    public ProgramareRequest(String dataSiOra, String motiv, Long medicId, Long pacientId) {
        this.dataSiOra = dataSiOra;
        this.motiv = motiv;
        this.medicId = medicId;
        this.pacientId = pacientId;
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

    public Long getMedicId() {
        return medicId;
    }

    public void setMedicId(Long medicId) {
        this.medicId = medicId;
    }

    public Long getPacientId() {
        return pacientId;
    }

    public void setPacientId(Long pacientId) {
        this.pacientId = pacientId;
    }
}
