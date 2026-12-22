package com.portafolio.portafolio_backen.rest;

import com.portafolio.portafolio_backen.model.Skill;
import com.portafolio.portafolio_backen.service.ISkillService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/skill")
public class SkillRestController {

    private final ISkillService skillService;

    public SkillRestController(ISkillService skillService) {
        this.skillService = skillService;
    }

    // GET: obtener todos los registros (listar)
    @GetMapping("/all")
    public List<Skill> findAll() {
        return skillService.findAll();
    }

    // GET: obtener un registro por su identificador (buscar)
    @GetMapping("/{id}")
    public Skill findBy(@PathVariable Long id) {
        Optional<Skill> skill = skillService.findById(id);
        if (skill.isPresent()) {
            return skill.get();
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no disponible para el ID: " + id);
        }
    }

    // POST: crear un nuevo registro (inserción)
    @PostMapping()
    public ResponseEntity<Skill> create(@RequestBody Skill skill) {
        Skill newSkill = skillService.save(skill);
        return new ResponseEntity<>(newSkill, HttpStatus.CREATED);
    }

    // PUT: actualizar un registro existente
    @PutMapping("/{id}")
    public Skill update(@PathVariable Long id, @RequestBody Skill skill) {
        skill.setId(id);
        return skillService.save(skill);
    }

    // DELETE: eliminar un registro por su identificador
    @DeleteMapping
    public void deleteById(@PathVariable Long id) {
        skillService.deleteById(id);
    }

}

