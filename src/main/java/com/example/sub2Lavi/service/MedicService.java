package com.example.sub2Lavi.service;

import com.example.sub2Lavi.model.Medic;
import com.example.sub2Lavi.repository.MedicRepository;
import com.example.sub2Lavi.response.MedicResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MedicService {
    private final MedicRepository medicRepository;

    public MedicService(MedicRepository medicRepository) {
        this.medicRepository = medicRepository;
    }

    public List<MedicResponse> getAll(){
        return medicRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private MedicResponse toResponse(Medic m){
        MedicResponse r =new MedicResponse();
        r.setId(m.getId());
        r.setNume(m.getNume());
        r.setSpecializare(m.getSpecializare());
        return r;
    }
}
