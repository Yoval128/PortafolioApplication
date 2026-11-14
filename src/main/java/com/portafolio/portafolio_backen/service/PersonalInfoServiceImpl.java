package com.portafolio.portafolio_backen.service;

import com.portafolio.portafolio_backen.exception.ValidationException;
import com.portafolio.portafolio_backen.model.PersonalInfo;
import com.portafolio.portafolio_backen.repository.IPersonaInfoRepository;
import com.sun.jdi.connect.VMStartException;
import org.springframework.stereotype.Service;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Validator;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Optional;

@Service
public class PersonalInfoServiceImpl implements IPersonalInfoService {

    private final IPersonaInfoRepository personaInfoRepository;
    private final Validator validator;

    public PersonalInfoServiceImpl(IPersonaInfoRepository personaInfoRepository, Validator validator) {
        this.personaInfoRepository = personaInfoRepository;
        this.validator = validator;
    }


    @Override
    public PersonalInfo save(PersonalInfo personalInfo) {
        BindingResult result = new BeanPropertyBindingResult(personalInfo, "personalInfo");

        validator.validate(personalInfo, result);

        if (result.hasErrors()) {
            throw new ValidationException(result);
        }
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
