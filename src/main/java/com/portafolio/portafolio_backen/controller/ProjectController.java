package com.portafolio.portafolio_backen.controller;

import com.portafolio.portafolio_backen.dto.ProjectDto;
import com.portafolio.portafolio_backen.dto.ProjectMapper;
import com.portafolio.portafolio_backen.model.Project;
import com.portafolio.portafolio_backen.service.IProjectServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/projects")
public class ProjectController {
    private final IProjectServices projectServices;

    @GetMapping
    public String getAll(Model model) {
        List<ProjectDto> projects = projectServices.findAll()
                .stream()
                .map(ProjectMapper::toDto)
                .toList();
        model.addAttribute("projects", projects);
        return "projects/list";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("project") ProjectDto projectDto) {
        Project project = ProjectMapper.toEntity(projectDto);
        projectServices.save(project);
        return "redirect:/projects";

    }
}
