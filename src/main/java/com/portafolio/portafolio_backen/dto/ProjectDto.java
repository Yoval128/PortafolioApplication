package com.portafolio.portafolio_backen.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;

@Data
@NoArgsConstructor
public class ProjectDto {
    private Long id;
    @NotBlank(message = "El titulo es obligatorio")
    @Size(min = 2, max = 255, message = "El titulo debe tener entre 2 y 255 caracteres.")
    private String title;
    @Size(min = 10, message = "La descripccion debe tener al menos 10 caracteres.")
    @NotBlank(message = "La descripccion es obligatorio")
    private String description;
    @URL(message = "La URL debe tener un formato valudo")
    private String imageUrl;
    @URL(message = "La URL debe tener un formato valudo")
    private String projectUrl;
    @NotNull(message = "El ID de informacion personal no puede ser nulo")
    @Min(value = 1, message = "El ID de informacion perosnal debe ser un numero positivo")
    private Long personalInfoId;

}
