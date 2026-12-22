package com.portafolio.portafolio_backen.rest;

import com.portafolio.portafolio_backen.model.Education;
import com.portafolio.portafolio_backen.service.IEducationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/education")
public class EducationRestController {
    private final IEducationService educationService;

    public EducationRestController(IEducationService educationService) {
        this.educationService = educationService;
    }

    // GET: obtener todos los registros (listar)
    @GetMapping("/all")
    public List<Education> findAll() {
        return educationService.findAll();
    }

    // GET: obtener un registro por su identificador (buscar)
    @GetMapping("/{id}")
    public Education findById(@PathVariable Long id) {
        Optional<Education> education = educationService.findById(id);
        // Validar si el registro existe
        if (education.isPresent()) {
            return education.get();
        } else {
            // Lanzar una excepción HTTP 404 si el registro no existe
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Registro no disponible para el ID: " + id
            );
        }
    }

    @PostMapping
    public ResponseEntity<Education> createEducation(@RequestBody Education education) {
        Education neweducation = educationService.save(education);
        return new ResponseEntity<>(neweducation, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Education update(@PathVariable Long id, @RequestBody Education education){
        education.setId(id);
        return educationService.save(education);
    }

    @DeleteMapping("/{id}")
    public void deleteBy(@PathVariable Long id){
        educationService.deleteById(id);
    }


}
