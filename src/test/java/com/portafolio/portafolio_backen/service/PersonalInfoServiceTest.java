package com.portafolio.portafolio_backen.service;

import com.portafolio.portafolio_backen.exception.ValidationException;
import com.portafolio.portafolio_backen.model.PersonalInfo;
import com.portafolio.portafolio_backen.repository.IPersonaInfoRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class PersonalInfoServiceTest {

    @Autowired
    private IPersonalInfoService personalInfoService;
    @Autowired
    private IPersonaInfoRepository personalInfoRepository;

    @Test
    void testSaveValidEducation() {
        PersonalInfo personalInfo = new PersonalInfo(null, "Harry", "Styles", "Desarollador Jr", "/img", "/img", 1, "harry@pruebamo.com", "722122121", "link/ww", "github/");
        PersonalInfo personalInfoSave = personalInfoService.save(personalInfo);

        assertNotNull(personalInfo.getId(), "La entidad guardada debe tener un ID asignado");
        assertNotNull(personalInfoRepository
                .findById(personalInfoSave.getId())
                .orElse(null), "La entidad guardada debe existir en la base de datos");
    }

    @Test
    void testInvalidEducation() {
        PersonalInfo personalInfo = new PersonalInfo(null, "", "Styles", "Desarollador Jr", "/img", "/img", 1, "harry@pruebamo.com", "722122121", "link/ww", "github/");
        assertThrows(ValidationException.class, () -> personalInfoService.save(personalInfo), "Debe lanzarse una validationExeption cuando el nombre del personaInfo este vacio");
    }
}
