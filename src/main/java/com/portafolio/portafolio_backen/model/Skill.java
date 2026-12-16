package com.portafolio.portafolio_backen.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Skill {

    private Long id; //Clave Primaria
    private String name;
    private Integer levelPercentage;
    private String iconClass;

    private Long personalInfoId;

}
