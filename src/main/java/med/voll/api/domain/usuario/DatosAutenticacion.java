package med.voll.api.domain.usuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record DatosAutenticacion(
        @NotBlank(message = "El login no puede estar vacío")
        @Email(message = "El login debe ser un email válido") // O @Size(min = 4, max = 50) si el login no es un email
        String login,
        @NotBlank(message = "La contraseña no puede estar vacía")
        @Size(min = 6, max = 100, message = "La contraseña debe tener una longitud válida")
        String contrasena
) {
}
