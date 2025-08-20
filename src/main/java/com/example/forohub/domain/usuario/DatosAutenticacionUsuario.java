package com.example.forohub.domain.usuario;

import jakarta.validation.constraints.NotBlank;

public record DatosAutenticacionUsuario(
        @NotBlank String correoElectronico,
        @NotBlank String contraseña
) {
}
