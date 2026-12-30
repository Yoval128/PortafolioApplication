package com.portafolio.portafolio_backen.controller;

import com.portafolio.portafolio_backen.dto.SkillDto;
import com.portafolio.portafolio_backen.mapper.SkillMapper;
import com.portafolio.portafolio_backen.model.Skill;
import com.portafolio.portafolio_backen.service.ISkillService;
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
@RequestMapping("/skills")
@RequiredArgsConstructor
public class SkillController {

    private final ISkillService skillService;

    @GetMapping
    public String listSkill(Model model) {
        List<Skill> skills = skillService.findAll();
        List<SkillDto> skillDtos = skillService.findAll()
                .stream()
                .map(SkillMapper::toDo)
                .toList();

        model.addAttribute("skills", skillDtos);
        return "skills/list-skill";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("skillDto", new SkillDto());
        return "skills/form-skill";
    }

    @PostMapping("/save")
    public String saveSkill(@Valid @ModelAttribute("skillDto") SkillDto skillDto,
                            BindingResult result) {
        if (result.hasErrors()) {
            return "skills/form-skill";
        }

        try {
            Skill skill = SkillMapper.toEntity(skillDto);
            skillService.save(skill);
            return "redirect:/skills";
        } catch (Exception e) {
            e.printStackTrace();
            return "error-page";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Skill> skillOPtional = skillService.findById(id);

        if (skillOPtional.isPresent()) {
            SkillDto skillDto = SkillMapper.toDo(skillOPtional.get());
            model.addAttribute("skillDto", skillDto);
            return "skills/form-skill";
        } else {
            model.addAttribute("erroMessage", "Habilidad no encontrada con el Id" + id);
            return "redirect:skills";
        }
    }

    @GetMapping("/personalInfo/{personalInfoId}")
    public String listSkillByPersonalInfo(@PathVariable Long personalInfoId, Model model) {
        List<Skill> skills = skillService.findSkillByPersonaInfoId(personalInfoId);

        List<SkillDto> skillDtos = skills.stream().map(SkillMapper::toDo).toList();

        model.addAttribute("skills", skillDtos);
        return "skills/list-skill";
    }

    @PostMapping("/delete/{id}")
    public String deleteSkill(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            skillService.deleteById(id);
            redirectAttributes.addFlashAttribute("message", "Skill deleted successfully");
        }catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", "Error al eliminar el Skill" + e.getMessage());
        }

        return "redirect:/skills";
    }

}
