package com.example.sub2Lavi.controller;

import com.example.sub2Lavi.request.ProgramareRequest;
import com.example.sub2Lavi.service.MedicService;
import com.example.sub2Lavi.service.PacientService;
import com.example.sub2Lavi.service.ProgramareService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProgramareController {
    private final PacientService pacientService;
    private final MedicService medicService;
    private final ProgramareService programareService;

    public ProgramareController(PacientService pacientService, MedicService medicService, ProgramareService programareService) {
        this.pacientService = pacientService;
        this.medicService = medicService;
        this.programareService = programareService;
    }

    @GetMapping("/programari/nou")
    private String programareNoua(Model model){
        model.addAttribute("programareRequest", new ProgramareRequest());
        model.addAttribute("pacienti",pacientService.getAll());
        model.addAttribute("medici",medicService.getAll());
        return "programare-noua";
    }

    @PostMapping("/programari/nou")
    private String salveaza(@ModelAttribute ProgramareRequest programareRequest){
        programareService.depuneProgramare(programareRequest);
        return "redirect:/home";
    }
}
