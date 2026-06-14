package com.example.sub2Lavi.controller;

import com.example.sub2Lavi.service.MedicService;
import com.example.sub2Lavi.service.PacientService;
import com.example.sub2Lavi.service.ProgramareService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    private final MedicService medicService;
    private final PacientService pacientService;
    private final ProgramareService programareService;

    public HomeController(MedicService medicService, PacientService pacientService, ProgramareService programareService) {
        this.medicService = medicService;
        this.pacientService = pacientService;
        this.programareService = programareService;
    }

    @GetMapping("/home")
    public String home(Model model, @RequestParam(required = false) String stare){
        model.addAttribute("medici",medicService.getAll());
        model.addAttribute("pacienti",pacientService.getAll());
        model.addAttribute("programari",programareService.getByStare(stare));
        model.addAttribute("stareSelectata",stare);
        return "home";
    }

    @PostMapping("/programari/anuleaza/{id}")
    public String anuleaza(@PathVariable Long id){
        programareService.anuleaza(id);
        return "redirect:/home";
    }
}
