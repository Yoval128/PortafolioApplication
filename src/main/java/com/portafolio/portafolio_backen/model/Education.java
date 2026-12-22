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
    private String degree;
    private String institution;
    private LocalDate startDate;
    private LocalDate endDate; // Puede ser nulo
    private String Description;

    private Long personalInfoId;
}
