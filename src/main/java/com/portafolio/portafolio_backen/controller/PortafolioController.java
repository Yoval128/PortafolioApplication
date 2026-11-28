package com.portafolio.portafolio_backen.controller;

import com.portafolio.portafolio_backen.model.PersonalInfo;
import com.portafolio.portafolio_backen.service.IPersonalInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor

public class PortafolioController {
    private final IPersonalInfoService personalInfoService;

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("personalInfo", new PersonalInfo());
        return "form";
    }

    @PostMapping("/personal-info-save")
    public String savePersonInfo(@ModelAttribute("personalInfo") PersonalInfo personalInfo) {
        personalInfoService.save(personalInfo);
        return "redirect:/";
    }
}
