package com.portafolio.portafolio_backen.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EducationDto {
    private Long id; //Clave Primaria
    @NotBlank(message = "El grado academico no puede estar vacio")
    private String degree;
    @NotBlank(message = "El nombre de la institucion no puede estar vacio")
    private String institution;
    @PastOrPresent(message ="La fecha de inicio no puede ser futura")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;
    @PastOrPresent(message = "La fecha no puedee ser futuro")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate; // Puede ser nulo
    @NotBlank(message = "La descripccion no puede ir vacio")
    private String description;

    private Long personalInfoId;
}
