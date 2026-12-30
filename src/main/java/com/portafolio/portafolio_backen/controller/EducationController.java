package com.portafolio.portafolio_backen.controller;

import com.portafolio.portafolio_backen.dto.EducationDto;
import com.portafolio.portafolio_backen.mapper.EducationMapper;
import com.portafolio.portafolio_backen.model.Education;
import com.portafolio.portafolio_backen.service.EducationServiceImpl;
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
@RequestMapping("/education")
@RequiredArgsConstructor
public class EducationController {

    private final EducationServiceImpl educationServiceImpl;

    @GetMapping()
    public String listEducation(Model model) {
        List<Education> educationList = educationServiceImpl.findAll();
        List<EducationDto> educationDto = educationList.
                stream().map(EducationMapper::toDto)
                .toList();
        model.addAttribute("educationDto", educationDto);
        return "education/list-education";
    }

    @GetMapping("/new-education")
    public String showCreateForm(Model model) {
        model.addAttribute("educationDto", new EducationDto());
        return "education/form-education";
    }

    @PostMapping("/save")
    public String saveEducation(@Valid @ModelAttribute("educationDto") EducationDto educationDto,
                                BindingResult result) {

        if (result.hasErrors()) {
            return "education/form-education";
        }

        try {
            Education education = EducationMapper.toEntity(educationDto);
            educationServiceImpl.save(education);
            return "redirect:/education";
        } catch (Exception e) {
            e.printStackTrace();
            return "error-page";
        }
    }

    @GetMapping("edit/{id}")
    public String showEducationForm(@PathVariable Long id, Model model) {

        Optional<Education> educationOptional = educationServiceImpl.findById(id);
        if (educationOptional.isPresent()) {
            EducationDto educationDto = EducationMapper.toDto(educationOptional.get());
            model.addAttribute("educationDto", educationDto);
            return "education/form-education";
        } else {
            model.addAttribute("errorMessage", "Education not found");
            return "error-page";
        }
    }

    @GetMapping("/personalInfoId/{personalInfoId}")
    public String listEducationsByPersonaInfoId(@PathVariable Long personalInfoId, Model model) {
        List<Education> educations = educationServiceImpl.findEducationByPersonalInfoId(personalInfoId);
        List<EducationDto> educationDtos = educations.stream().map(EducationMapper::toDto)
                .toList();
        model.addAttribute("educations", educationDtos);
        return "education/list-educations";
    }

    @PostMapping("/delete/{id}")
    public String deleteEducation(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            educationServiceImpl.deleteById(id);
            redirectAttributes.addFlashAttribute("message", "Education deleted");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Education delete failed" + e.getMessage());
        }
        return "redirect:/education";
    }

}
