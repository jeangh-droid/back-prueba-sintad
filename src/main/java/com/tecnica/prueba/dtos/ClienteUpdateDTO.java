package com.tecnica.prueba.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteUpdateDTO {

    @Size(min = 1, max = 50, message = "El nombre no puede estar vacío y debe tener maximo 50 caracteres")
    private String nombre;

    @Size(min = 1, max = 50, message = "El apellido no puede esta vacío y debe tener maximo 50 caracteres")
    private String apellido;

    @Email(message = "El formato del correo no es válido")
    private String correo;

    @Pattern(
            regexp = "^\\d{9}$",
            message = "El teléfono debe contener 9 dígitos"
    )
    private String telefono;

    private Boolean estado;
}
