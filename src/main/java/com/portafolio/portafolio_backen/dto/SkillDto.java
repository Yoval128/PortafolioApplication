package com.portafolio.portafolio_backen.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SkillDto {
    private Long id; //Clave Primaria
    @NotBlank(message = "El nombre no puede estar vacio")
    private String name;
    @Min(value = 1, message = "El porcentaje minimo debe ser 1")
    @Max(value = 100, message = "El porcentaje maximo debe ser 100")
    private Integer levelPercentage;
    @NotBlank(message = "El icono no puede estar vacio")
    private String iconClass;
    @NotNull(message = "El ID de la infrioacion personal es obligatorio")
    private Long personalInfoId;
}
