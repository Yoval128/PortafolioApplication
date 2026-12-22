package com.portafolio.portafolio_backen.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;

@Data
@RequiredArgsConstructor
@NoArgsConstructor
public class ExperienceDto {
    private Long id;
    @NotBlank(message = "El titulo de trabajo no puede ir vacio")
    private String jobTitle;
    @NotBlank(message = "El Nombre de la compañia no puede ir vacio")
    private String companyName;
    @PastOrPresent(message = "La fecha no puede ser futura")
    private LocalDate startDate;
    @PastOrPresent(message = "La fecha no puede ser anterior")
    private LocalDate endDate;
    @NotBlank(message = "La deescripccion es obligatoria")
    private String description;

    private Long personalInfoId;
}
