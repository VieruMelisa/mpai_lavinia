package com.example.sub2Lavi;

import com.example.sub2Lavi.model.Medic;
import com.example.sub2Lavi.model.Pacient;
import com.example.sub2Lavi.model.Programare;
import com.example.sub2Lavi.model.StareProgramare;
import com.example.sub2Lavi.repository.MedicRepository;
import com.example.sub2Lavi.repository.PacientRepository;
import com.example.sub2Lavi.repository.ProgramareRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Objects;

@Component
public class DataLoader implements CommandLineRunner {
    private final MedicRepository medicRepository;
    private final PacientRepository pacientRepository;
    private final ProgramareRepository programareRepository;

    public DataLoader(MedicRepository medicRepository, PacientRepository pacientRepository, ProgramareRepository programareRepository) {
        this.medicRepository = medicRepository;
        this.pacientRepository = pacientRepository;
        this.programareRepository = programareRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(Objects.requireNonNull(getClass().getResourceAsStream("/medici.txt"))));
        String linie = reader.readLine();
        while(linie!=null){
            String[] parts = linie.split(",");
            Medic m = new Medic();
            m.setNume(parts[0]);
            m.setSpecializare(parts[1]);
            medicRepository.save(m);
            linie= reader.readLine();
        }
        reader.close();

        BufferedReader readerPacienti = new BufferedReader(new InputStreamReader(Objects.requireNonNull(getClass().getResourceAsStream("/pacienti.txt"))));
        String liniePacienti=readerPacienti.readLine();
        while(liniePacienti!=null){
            String[] parts = liniePacienti.split(",");
            Pacient p = new Pacient();
            p.setNume(parts[0]);
            p.setEmail(parts[1]);
            pacientRepository.save(p);
            liniePacienti=readerPacienti.readLine();
        }
        readerPacienti.close();

        BufferedReader readerProgramari = new BufferedReader(new InputStreamReader(Objects.requireNonNull(getClass().getResourceAsStream("/programari.txt"))));
        String linieProgramari = readerProgramari.readLine();
        while(linieProgramari!=null){
            if(!linieProgramari.trim().isEmpty()){
                String[] parts = linieProgramari.split(",");
                if(parts.length>=5){
                    String dataSiOra = parts[0].trim();
                    String motiv = parts[1].trim();
                    StareProgramare stareProgramare= StareProgramare.valueOf(parts[2].trim().toUpperCase());
                    Long medicId= Long.valueOf(parts[3].trim());
                    Long pacientId= Long.valueOf(parts[4].trim());

                    Programare programare = new Programare();
                    programare.setDataSiOra(dataSiOra);
                    programare.setStareProgramare(stareProgramare);
                    programare.setMotiv(motiv);
                    medicRepository.findById(medicId).ifPresent(programare::setMedic);
                    pacientRepository.findById(pacientId).ifPresent(programare::setPacient);
                    programareRepository.save(programare);
                }
            }
            linieProgramari=readerProgramari.readLine();
        }
        readerProgramari.close();
    }
}
