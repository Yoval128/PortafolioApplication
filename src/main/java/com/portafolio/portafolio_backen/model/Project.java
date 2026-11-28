package com.portafolio.portafolio_backen.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Project {

    private Long id;
    @NotBlank(message = "El titulo es obligatorio")
    private String title;
    @NotBlank(message = "La descripccion es obligatoria")
    private String description;
    @NotBlank(message = "La imagen es obligatoria")
    private String imageUrl;
    @NotBlank(message = "El projecto es obligatorio")
    private String projectUrl;

    private Long personalInfoId;

}
