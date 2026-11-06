package com.portafolio.portafolio_backen.repository;

import com.portafolio.portafolio_backen.model.Skill;

import java.util.List;
import java.util.Optional;

public interface ISkillRepository {
    //Metodo para guardar
    Skill save(Skill skill);

    //Metodo para buscar por Id
    Optional<Skill> findById(Long id);

    //Metodo para obtener toda la lista
    List<Skill> findAll();

    //Metodo para eliminar
    void deleteById(Long id);

    //Lista todos los datso que coincidan con personalInfo
    //
    List <Skill> findByPersonalInfo(Long personalInfoId);
}

