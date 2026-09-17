package com.portafolio.portafolio_backen.service;

import com.portafolio.portafolio_backen.model.PersonalInfo;

import java.util.List;
import java.util.Optional;

public interface IPersonalInfoService {

    PersonalInfo save(PersonalInfo personalInfo);

    Optional<PersonalInfo> findById(Long id);

    List<PersonalInfo> finAll();

    void deleteById(Long id);

}
