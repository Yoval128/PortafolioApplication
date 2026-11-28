package com.portafolio.portafolio_backen.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Education {
    private Long id; //Clave Primaria
    @NotBlank(message = "El grado academico no puede estar vacio")
    private String degree;
    @NotBlank(message = "El nombre de la institucion no puede estar vacio")
    private String institution;
    @NotBlank(message = "La fecha no puede estar vacia")
    @PastOrPresent(message ="La fecha de inicio no puede ser futura")
    private LocalDate startDate;
    @PastOrPresent(message = "La fecha no puedee ser futuro")
    private LocalDate endDate; // Puede ser nulo
    @NotBlank(message = "La descripccion no puede ir vacio")
    private String Description;
    private Long personalInfoId;
}
