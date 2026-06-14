package com.example.sub2Lavi.repository;

import com.example.sub2Lavi.model.Programare;
import com.example.sub2Lavi.model.StareProgramare;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProgramareRepository extends JpaRepository<Programare, Long> {
    List<Programare> findByStareProgramare(StareProgramare stareProgramare);
}
