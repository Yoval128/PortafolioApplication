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

public class Experience {

    private Long id;
    @NotBlank(message = "El titulo de trabajo no puede ir vacio")
    private String jobTitle;
    @NotBlank(message = "El Nombre de la compañia no puede ir vacio")
    private String companyName;
    @NotBlank(message = "La fecha de inicio es obligatoria")
    @PastOrPresent(message = "La fecha no puede ser futura")
    private LocalDate startDate;
    @PastOrPresent(message = "La fecha no puede ser anterior")
    private LocalDate endDate;
    @NotBlank(message = "La deescripccion es obligatoria")
    private String description;

    private Long personalInfoId;


}
