package com.portafolio.portafolio_backen.controller;

import com.portafolio.portafolio_backen.dto.ExperienceDto;
import com.portafolio.portafolio_backen.dto.ExperienceMapper;
import com.portafolio.portafolio_backen.model.Experience;
import com.portafolio.portafolio_backen.service.ExperienceServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@RequestMapping("/experience")
public class ExperienceController {
    private final ExperienceServiceImpl experienceServiceImpl;

    @GetMapping()
    public String listExperience(Model model) {
        List<Experience> experienceList = experienceServiceImpl.findAll();

//        System.out.println("---- ENTIDADES ----");
//
//        experienceList.forEach(e ->
//                System.out.println("ID Entity: " + e.getId())
//        );

        List<ExperienceDto> experienceDto = experienceList
                .stream().map(ExperienceMapper::toDto)
                .toList();

//        System.out.println("---- DTO ----");
//
//        experienceDto.forEach(e ->
//                System.out.println("ID DTO: " + e.getId())
//        );

        model.addAttribute("experienceDto", experienceDto);
        return "experience/list-experience";
    }

    @GetMapping("/new-experience")
    public String showCreateForm(Model model) {
        model.addAttribute("experienceDto", new ExperienceDto());
        return "experience/form-experience";
    }

    @PostMapping("/save")
    public String saveExperience(@Valid @ModelAttribute("experienceDto") ExperienceDto experienceDto,
                                 BindingResult result) {

        if (result.hasErrors()) {
            return "experience/form-experience";
        }

        try {
            Experience experience = ExperienceMapper.toEntity(experienceDto);
            experienceServiceImpl.save(experience);
            return "redirect:/experience";
        } catch (Exception e) {
            e.printStackTrace();
            return "error-page";
        }
    }

    @GetMapping("edit/{id}")
    public String showExperienceForm(@PathVariable Long id, Model model) {

        Optional<Experience> experienceOptional = experienceServiceImpl.findId(id);
        if (experienceOptional.isPresent()) {
            ExperienceDto experienceDto = ExperienceMapper.toDto(experienceOptional.get());
            model.addAttribute("experienceDto", experienceDto);
            return "experience/form-experience";
        } else {
            model.addAttribute("errorMessage", "Experience not found");
            return "error-page";
        }
    }

    @GetMapping("/personalInfoId/{personalInfoId}")
    public String listExperiencesByPersonaInfoId(@PathVariable Long personalInfoId, Model model) {
        List<Experience> experiences = experienceServiceImpl.findByPersonalInfoId(personalInfoId);
        List<ExperienceDto> experienceDto = experiences.stream().map(ExperienceMapper::toDto)
                .toList();
        model.addAttribute("experiences", experienceDto);
        return "experiences/list-experiences";
    }

    @PostMapping("/delete/{id}")
    public String deleteExperience(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            experienceServiceImpl.deleteById(id);
            redirectAttributes.addFlashAttribute("message", "Experiences deleted");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Experiences delete failed" + e.getMessage());
        }
        return "redirect:/experience";
    }
}
