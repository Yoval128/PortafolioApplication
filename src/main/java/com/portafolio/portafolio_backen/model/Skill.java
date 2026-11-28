package com.portafolio.portafolio_backen.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Skill {

    private Long id; //Clave Primaria
    @NotBlank(message = "El nombre no puede estar vacio")
    private String name;
    @NotBlank(message = "El porcentaje no puede estar vacio")
    @Size(
            min = 1,
            max = 100,
            message = "El porsentaje debe ser de {min} a {max}"
    )
    private Integer levelPercentage;
    @NotBlank(message = "El icono no puede estar vacio")
    private String iconClass;

    private Long personalInfoId;

}
