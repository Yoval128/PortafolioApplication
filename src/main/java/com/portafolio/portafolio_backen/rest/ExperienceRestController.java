package com.portafolio.portafolio_backen.rest;

import com.portafolio.portafolio_backen.model.Experience;
import com.portafolio.portafolio_backen.service.IExperienceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/experience")
public class ExperienceRestController {

    private final IExperienceService experienceService;

    public ExperienceRestController(IExperienceService experienceService) {
        this.experienceService = experienceService;
    }

    // GET: obtener todos los registros (listar)
    @GetMapping("/all")
    public List<Experience> findAll() {

        // Invocar el servicio para recuperar todos los registros
        return experienceService.findAll();
    }

    // GET: obtener un registro por su identificador (buscar)
    @GetMapping("/{id}")
    public Experience findById(@PathVariable Long id) {

        // Invocar el servicio para buscar por ID
        Optional<Experience> experience = experienceService.findId(id);

        // Validar si el registro existe
        if (experience.isPresent()) {

            // Obtener y retornar la entidad encontrada
            return experience.get();

        } else {

            // Lanzar una excepción HTTP 404 si el registro no existe
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Registro no disponible para el ID: " + id
            );
        }
    }

    // POST: crear un nuevo registro (inserción)
    @PostMapping
    public ResponseEntity<Experience> create(
            @RequestBody Experience experience) {

        // Invocar el servicio para persistir la entidad
        Experience nuevaExperience = experienceService.save(experience);

        // Construir y retornar una respuesta HTTP 201 CREATED
        return new ResponseEntity<>(nuevaExperience, HttpStatus.CREATED);
    }

    // PUT: actualizar un registro existente
    @PutMapping("/{id}")
    public Experience update(
            @PathVariable Long id,
            @RequestBody Experience experience) {

        // Asignar el identificador recibido en la URL a la entidad
        experience.setId(id);

        // Invocar el servicio para actualizar la entidad
        return experienceService.save(experience);
    }

    // DELETE: eliminar un registro por su identificador
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {

        // Invocar el servicio para eliminar el registro
        experienceService.deleteById(id);
    }
}
