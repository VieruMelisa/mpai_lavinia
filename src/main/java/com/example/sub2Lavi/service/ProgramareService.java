package com.example.sub2Lavi.service;

import com.example.sub2Lavi.model.Programare;
import com.example.sub2Lavi.model.StareProgramare;
import com.example.sub2Lavi.repository.MedicRepository;
import com.example.sub2Lavi.repository.PacientRepository;
import com.example.sub2Lavi.repository.ProgramareRepository;
import com.example.sub2Lavi.request.ProgramareRequest;
import com.example.sub2Lavi.response.ProgramareResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProgramareService {
    private final ProgramareRepository programareRepository;
    private final MedicRepository medicRepository;
    private final PacientRepository pacientRepository;

    public ProgramareService(ProgramareRepository programareRepository, MedicRepository medicRepository, PacientRepository pacientRepository) {
        this.programareRepository = programareRepository;
        this.medicRepository = medicRepository;
        this.pacientRepository = pacientRepository;
    }

    public List<ProgramareResponse> getAll(){
        return programareRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    private ProgramareResponse toResponse(Programare p){
        ProgramareResponse r = new ProgramareResponse();
        r.setId(p.getId());
        r.setMotiv(p.getMotiv());
        r.setStareProgramare(p.getStareProgramare());
        r.setDataSiOra(p.getDataSiOra());
        r.setNumeMedic(p.getMedic().getNume());
        r.setNumePacient(p.getPacient().getNume());
        return r;
    }

    public void anuleaza(Long id){
        programareRepository.findById(id).ifPresent(programare -> {
            if(programare.getStareProgramare()== StareProgramare.SOLICITATA){
                programareRepository.delete(programare);
            }
        });
    }

    public List<ProgramareResponse> getByStare(String stare){
        if(stare == null || stare.isEmpty()){
            return getAll();
        }
        StareProgramare stareProgramare=StareProgramare.valueOf(stare.toUpperCase());
        return programareRepository.findByStareProgramare(stareProgramare)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public void depuneProgramare(ProgramareRequest programareRequest){
        Programare programare = new Programare();
        programare.setMotiv(programareRequest.getMotiv());
        programare.setStareProgramare(StareProgramare.SOLICITATA);
        programare.setDataSiOra(programareRequest.getDataSiOra());
        medicRepository.findById(programareRequest.getMedicId()).ifPresent(programare::setMedic);
        pacientRepository.findById(programareRequest.getPacientId()).ifPresent(programare::setPacient);
        programareRepository.save(programare);
    }
}
