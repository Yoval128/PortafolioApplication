package com.portafolio.portafolio_backen.service;

import com.portafolio.portafolio_backen.model.Project;

import java.util.List;

public interface IProjectServices {
    List<Project> findAll();
    Project save(Project project);
}
