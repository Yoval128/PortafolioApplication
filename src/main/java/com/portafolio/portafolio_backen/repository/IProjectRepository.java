package com.portafolio.portafolio_backen.repository;

import com.portafolio.portafolio_backen.model.Project;

import java.util.List;
import java.util.Optional;

public interface IProjectRepository {
    //Lista todos los projectos
    List<Project> findAll();

    //Busco un proyecto por ID
    Optional<Project> findById(Long id);

    // Persirtir los datos
    Project save(Project project);

    //Eliminar un project por Id
    void deleteById(Long id);
}
