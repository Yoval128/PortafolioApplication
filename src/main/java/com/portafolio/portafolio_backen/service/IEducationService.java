package com.portafolio.portafolio_backen.service;

import com.portafolio.portafolio_backen.model.Education;

import java.util.List;
import java.util.Optional;

public interface IEducationService {
    // Guardar o persistir (crear o actualizar)
    Education save(Education education);

    // Buscar por identificador
    Optional<Education> findById(Long id);

    // Obtener todos los registros
    List<Education> findAll();

    // Eliminar por identificador
    void deleteById(Long id);

    // Buscar por una entidad relacionada
    List<Education> findEducationByPersonalInfoId(Long personalInfoId);
}
