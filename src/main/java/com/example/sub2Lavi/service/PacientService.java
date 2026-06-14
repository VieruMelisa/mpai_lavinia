package com.example.sub2Lavi.service;

import com.example.sub2Lavi.model.Pacient;
import com.example.sub2Lavi.repository.PacientRepository;
import com.example.sub2Lavi.response.PacientResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PacientService {
    private final PacientRepository pacientRepository;

    public PacientService(PacientRepository pacientRepository) {
        this.pacientRepository = pacientRepository;
    }
    public List<PacientResponse> getAll(){
        return pacientRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    private PacientResponse toResponse(Pacient p){
        PacientResponse r =new PacientResponse();
        r.setId(p.getId());
        r.setEmail(p.getEmail());
        r.setNume(p.getNume());
        return r;
    }
}
