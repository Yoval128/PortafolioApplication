package com.portafolio.portafolio_backen.repository;

import com.portafolio.portafolio_backen.model.PersonalInfo;

import java.util.List;
import java.util.Optional;

public interface IPersonaInfoRepository {
    PersonalInfo save(PersonalInfo personalInfo); //Guardar
    Optional<PersonalInfo> findById(Long id); //Buscar Por Id
    List<PersonalInfo> findAll(); //BuscarTodo
    void deleteById(Long id); //Eliminar
}
