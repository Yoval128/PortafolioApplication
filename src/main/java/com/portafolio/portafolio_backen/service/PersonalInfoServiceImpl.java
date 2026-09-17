package com.portafolio.portafolio_backen.service;

import com.portafolio.portafolio_backen.model.PersonalInfo;
import com.portafolio.portafolio_backen.repository.IPersonaInfoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonalInfoServiceImpl implements IPersonalInfoService{

    private final IPersonaInfoRepository personaInfoRepository;

    public PersonalInfoServiceImpl(IPersonaInfoRepository personaInfoRepository) {
        this.personaInfoRepository = personaInfoRepository;
    }


    @Override
    public PersonalInfo save(PersonalInfo personalInfo) {
        return personaInfoRepository.save(personalInfo);
    }

    @Override
    public Optional<PersonalInfo> findById(Long id) {
        return personaInfoRepository.findById(id);
    }

    @Override
    public List<PersonalInfo> finAll() {
        return personaInfoRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        personaInfoRepository.deleteById(id);
    }
}
