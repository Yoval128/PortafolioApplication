package com.portafolio.portafolio_backen.service;

import com.portafolio.portafolio_backen.exception.ValidationException;
import com.portafolio.portafolio_backen.model.Skill;
import com.portafolio.portafolio_backen.repository.ISkillRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class SkillServiceTest {
    @Autowired
    private ISkillService skillService;
    @Autowired
    private ISkillRepository skillRepository;

    @Test
    void testSaveValidSkill() {

        Skill habilidad = new Skill(null, "Java", 90, "fab fa-java", 1L);

        Skill habilidadGuardada = skillService.save(habilidad);

        assertNotNull(
                habilidadGuardada.getId(),
                "La habilidad guardada debe tener un ID asignado"
        );

        assertNotNull(
                skillRepository
                        .findById(habilidadGuardada.getId())
                        .orElse(null),
                "La habilidad guardada debe existir en la base de datos"
        );
    }

    @Test
    void testInvalidSkill() {
        Skill invalidSkill = new Skill(null, "", 90, "fab fa-java", 1l);
        assertThrows(ValidationException.class, () -> skillService.save(invalidSkill),
                "Debe lanzarse una validation Exeption cuando el nombre del Skill este vacio");
    }


}
