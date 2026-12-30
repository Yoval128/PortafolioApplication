package com.portafolio.portafolio_backen.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    @NotNull(message = "El username el obligatorio")
    private String username;
    @NotNull(message = "La contraseña es obligatoria")
    private String password;
}
