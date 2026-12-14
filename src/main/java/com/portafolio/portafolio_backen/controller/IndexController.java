package com.portafolio.portafolio_backen.controller;

import com.portafolio.portafolio_backen.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class IndexController {

    private final IPersonalInfoService personalInfoService;
    private final IEducationService educationService;
    private final ISkillService skillService;
    private final IExperienceService experienceService;
    private final IProjectServices  projectServices;

    @GetMapping("/")
    public String showIndex(Model model) {
        System.out.println("Mostrando la pagina de inicio...");

        model.addAttribute("personalInfo", personalInfoService.finAll().getFirst());
        model.addAttribute("educationList", educationService.findAll());
        model.addAttribute("skillList", skillService.findAll());
        model.addAttribute("experienceList", experienceService.findAll());
        model.addAttribute("projectsList", projectServices.findAll());
        return "index";
    }

}
