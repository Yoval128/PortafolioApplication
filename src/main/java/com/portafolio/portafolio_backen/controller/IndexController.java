package com.portafolio.portafolio_backen.controller;

import com.portafolio.portafolio_backen.service.IEducationService;
import com.portafolio.portafolio_backen.service.IExperienceService;
import com.portafolio.portafolio_backen.service.IPersonalInfoService;
import com.portafolio.portafolio_backen.service.ISkillService;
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

    @GetMapping("/")
    public String showIndex(Model model) {
        System.out.println("Mostrando la pagina de inicio...");

        model.addAttribute("personalInfo", personalInfoService.finAll());
        model.addAttribute("education", educationService.findAll());
        model.addAttribute("skill", skillService.findAll());
        model.addAttribute("experience", experienceService.findAll());

        return "index";
    }

}
