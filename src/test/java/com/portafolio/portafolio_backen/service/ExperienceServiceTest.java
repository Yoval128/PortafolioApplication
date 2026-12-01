package com.portafolio.portafolio_backen.service;

import com.portafolio.portafolio_backen.exception.ValidationException;
import com.portafolio.portafolio_backen.model.Experience;
import com.portafolio.portafolio_backen.repository.IExperienceRepository;
import com.portafolio.portafolio_backen.rest.ExperienceController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class ExperienceServiceTest {
    @Autowired
    private IExperienceService experienceService;
    @Autowired
    private IExperienceRepository experienceRepository;

    @Test
    void testSaveValidExperience() {
        Experience experience = new Experience(null, "Junior", "UTVT", LocalDate.of(2022, 12, 20), LocalDate.of(2025, 05, 20), "Dev en laravel", 1L);
        Experience saveExperience = experienceService.save(experience);

        assertNotNull(saveExperience.getId(), "La entidad debe existir en el BD");
        assertNotNull(experienceRepository.findId(experience.getId()).orElse(null), "La experiencia guardada debe existir en la base de datos");
    }

    @Test
    void testInvalidEducation() {
        Experience experience = new Experience(null, "", "UTVT", LocalDate.of(2022, 12, 20), LocalDate.of(2025, 05, 20), "Dev en laravel", 1L);
        assertThrows(ValidationException.class, () -> experienceService.save(experience), "Debe lanzarse una validationExeption cuando el nombre del Skill este vacio");
    }
}
