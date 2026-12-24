package com.portafolio.portafolio_backen.controller;

import com.portafolio.portafolio_backen.dto.ExperienceDto;
import com.portafolio.portafolio_backen.dto.PersonalInfoDto;
import com.portafolio.portafolio_backen.dto.PersonalInfoMapper;
import com.portafolio.portafolio_backen.model.PersonalInfo;
import com.portafolio.portafolio_backen.service.IPersonalInfoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@RequestMapping("/personalInfo")
public class PersonalInfoController {
    private final IPersonalInfoService personalInfoService;
    private static final Long DEFAULT_PERSONAL_INFO_ID = 1L; // Asumimos un ID por defecto

    @GetMapping
    public String viewPersonalInfo(Model model) {
        return "redirect:/personalInfo/edit/" + DEFAULT_PERSONAL_INFO_ID;
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("personalInfoDto", new PersonalInfoDto());
        return "personalInfo/personalInfo-form";
    }

    @PostMapping("/save")
    public String savePersonalInfo(@Valid @ModelAttribute("personalInfoDto") PersonalInfoDto personalInfoDto,
                                   BindingResult result) {

        if (result.hasErrors()) {
            return "personalInfo/personalInfo-form";
        }

        try {
            PersonalInfo personalInfo = PersonalInfoMapper.toEntity(personalInfoDto);
            personalInfoService.save(personalInfo);
            return "redirect:/personalInfo/edit/" + personalInfo.getId();
        } catch (Exception e) {
            e.printStackTrace();
            return "error-page";
        }
    }

    @GetMapping("edit/{id}")
    public String showExperienceForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {

        Optional<PersonalInfo> personalInfoOptional = personalInfoService.findById(id);
        if (personalInfoOptional.isPresent()) {
            PersonalInfoDto personalInfoDto = PersonalInfoMapper.toDto(personalInfoOptional.get());
            model.addAttribute("personalInfoDto", personalInfoDto);
            return "personalInfo/personalInfo-form";
        } else {
            model.addAttribute("personalInfoDto", new PersonalInfoDto());
            redirectAttributes.addFlashAttribute("error", "No se encontró información personal. Por favor, crea una nueva.");
            return "personalInfo/personalInfo-form";
        }
    }

}
