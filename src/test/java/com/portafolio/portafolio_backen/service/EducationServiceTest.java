package com.portafolio.portafolio_backen.service;

import com.portafolio.portafolio_backen.exception.ValidationException;
import com.portafolio.portafolio_backen.model.Education;
import com.portafolio.portafolio_backen.repository.IEducationRepository;
import net.bytebuddy.asm.Advice;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class EducationServiceTest {
    @Autowired
    private IEducationService educationService;
    @Autowired
    private IEducationRepository educationRepository;

    @Test
    void testSaveValidEducation() {
        Education education = new Education(null, "Ing", "UTVT", LocalDate.of(2015, 05, 12), LocalDate.of(2019, 12, 05), "Desarrollo de software", 1L);
        Education educationSave = educationService.save(education);

        assertNotNull(educationRepository.findById(educationSave.getId()).orElse(null),
                "La entidad guardad debe existir en la base de datos");
    }

    @Test
    void testInvalidEducation() {
        Education invalidEducation = new Education(null, "", "UTVT", LocalDate.of(2015, 05, 12), LocalDate.of(2019, 12, 05), "Desarrollo de software", 1L);
        assertThrows(ValidationException.class, () -> educationService.save(invalidEducation), "Debe lanzarse una validationExeption cuando el nombre del Skill este vacio");
    }
}
