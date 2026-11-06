package com.portafolio.portafolio_backen.repository;

import com.portafolio.portafolio_backen.model.Education;

import java.util.List;
import java.util.Optional;

public interface IEducationRepository {

    // Persistir una educación (crear o actualizar)
    Education save(Education education);

    // Buscar una educación por su ID
    Optional<Education> findById(Long id);

    // Obtener todas las educaciones
    List<Education> findAll();

    //Eliminar por identificador
    void deleteById(Long id);

    // Buscar por un atributo específico
    List<Education> findEducationByPersonalInfoId(Long personalInfoId);


}
