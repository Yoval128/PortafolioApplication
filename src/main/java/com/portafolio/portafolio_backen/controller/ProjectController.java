package com.portafolio.portafolio_backen.controller;

import com.portafolio.portafolio_backen.dto.ProjectDto;
import com.portafolio.portafolio_backen.mapper.ProjectMapper;
import com.portafolio.portafolio_backen.model.Project;
import com.portafolio.portafolio_backen.service.FileStorageService;
import com.portafolio.portafolio_backen.service.IProjectServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/projects")
public class ProjectController {
    private final IProjectServices projectServices;
    private final FileStorageService fileStorageService;

    @GetMapping
    public String getAll(Model model) {
        List<ProjectDto> projects = projectServices.findAll()
                .stream()
                .map(ProjectMapper::toDto)
                .toList();
        model.addAttribute("projects", projects);
        return "projects/list";
    }

    @GetMapping("/new-project")
    public String showForm(Model model) {
        model.addAttribute("projectDto", new ProjectDto());
        return "projects/form-project";

    }

    @PostMapping("/save")
    public String saveProject(@Valid @ModelAttribute("projectDto") ProjectDto projectDto, BindingResult result,
                              @RequestParam("file") MultipartFile file
    ) {
        if (file.isEmpty()) {
            result.rejectValue("imageUrl", "file.required", "La imegn del proyecto es obligatorio");
        }

        if (result.hasErrors()) {
            return "projects/form-project";
        }
        try {
            String imageUrl = fileStorageService.storeFile(file);

            projectDto.setImageUrl(imageUrl);

            Project project = ProjectMapper.toEntity(projectDto);

            projectServices.save(project);

            return "redirect:/projects";
        } catch (IOException e) {
            return "error-page";
        }
    }
}
