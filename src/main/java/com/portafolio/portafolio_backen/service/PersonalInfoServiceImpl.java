package com.portafolio.portafolio_backen.service;

import com.portafolio.portafolio_backen.exception.ValidationException;
import com.portafolio.portafolio_backen.model.PersonalInfo;
import com.portafolio.portafolio_backen.repository.IPersonaInfoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Validator;
import java.util.List;
import java.util.Optional;

@Service
public class PersonalInfoServiceImpl implements IPersonalInfoService {

    private final IPersonaInfoRepository personaInfoRepository;

    public PersonalInfoServiceImpl(IPersonaInfoRepository personaInfoRepository, Validator validator) {
        this.personaInfoRepository = personaInfoRepository;
    }

    @Override
    @Transactional
    public PersonalInfo save(PersonalInfo personalInfo) {
        return personaInfoRepository.save(personalInfo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PersonalInfo> findById(Long id) {
        return personaInfoRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PersonalInfo> finAll() {
        return personaInfoRepository.findAll();
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        personaInfoRepository.deleteById(id);
    }
}
