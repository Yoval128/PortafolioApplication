package com.portafolio.portafolio_backen.service;

import com.portafolio.portafolio_backen.model.Education;
import com.portafolio.portafolio_backen.repository.IEducationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.Validator;

import java.util.List;
import java.util.Optional;

@Service
public class EducationServiceImpl implements IEducationService {


    private final IEducationRepository educationRepository;

    public EducationServiceImpl(IEducationRepository educationRepository, Validator validator) {
        this.educationRepository = educationRepository;
    }

    @Override
    @Transactional
    public Education save(Education education) {

        return educationRepository.save(education);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Education> findById(Long id) {
        return educationRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Education> findAll() {
        return educationRepository.findAll();
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        educationRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Education> findEducationByPersonalInfoId(Long personalInfoId) {
        return educationRepository.findEducationByPersonalInfoId(personalInfoId);
    }
}
