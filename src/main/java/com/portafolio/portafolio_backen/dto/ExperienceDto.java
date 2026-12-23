package com.portafolio.portafolio_backen.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ExperienceDto {
    private Long id;
    @NotBlank(message = "El titulo de trabajo no puede ir vacio")
    private String jobTitle;
    @NotBlank(message = "El Nombre de la compañia no puede ir vacio")
    private String companyName;
    @PastOrPresent(message = "La fecha no puede ser futura")
    @NotNull(message = "La fecha de inciio no puede ser nula")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent(message = "La fecha no puede ser anterior")
    private LocalDate endDate;
    @NotBlank(message = "La deescripccion es obligatoria")
    private String description;

    private Long personalInfoId;
}
