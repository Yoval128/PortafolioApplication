package com.portafolio.portafolio_backen.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonalInfoDto {
    private Long id; //Clave Primaria
    @NotBlank(message = "El nombre no puede estar vació")
    private String firstName;
    @NotBlank(message = "Los apellidos no deben estar vacios")
    private String lastName;
    @NotBlank(message = "El titulo no puede estar vació")
    private String title;
    @NotBlank(message = "Debe tneer una descripccion")
    private String profileDescription;
    @NotBlank(message = "La imagen no puede estar vacia")
    private String profileImageUrl;
    @Min(value = 0, message = "Los años de experencia no pueden ser negativos")
    private Integer yearsOfExperience;
    @Email(message = "El email no es valido")
    @NotBlank(message = "El email no puede etsar vacio")
    private String email;
    @NotBlank(message = "El numero telefonic no debe estar vacio")
    private String phone;
    @URL(message = "La URL de LinkedIn no es válida")
    @NotBlank(message = "No puede estar vacio este campo")
    private String linkedinUrl;
    @URL(message = "La URL de github no es válida")
    @NotBlank(message = "No puede estar vacio este campo")
    private String githubUrl;

}
