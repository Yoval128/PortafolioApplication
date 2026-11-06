package com.portafolio.portafolio_backen.repository;

import com.portafolio.portafolio_backen.model.Experience;

import java.util.List;
import java.util.Optional;

public interface IExperienceRepository {
    // Guardar o persistir (crear o actualizar)
    Experience save(Experience experience);

    // Buscar por identificador
    Optional<Experience> findId(Long id);

    // Obtener todos los registros
    List<Experience> findAll();

    // Eliminar por identificador
    void deleteById(Long id);

    // Buscar por una entidad relacionada
    List<Experience> findByPersonalInfoId(Long personalInfoId);
}
