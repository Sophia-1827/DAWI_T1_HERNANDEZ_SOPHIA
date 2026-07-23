package com.cibertec.DAWI_T1_HERNANDEZ_SOPHIA.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Trabajador {
    // Se usa Integer (clase envoltorio) y no int porq un Trabajador nuevo, antes de guardarse
    // todavia no tiene id (viene nul desde el formulario)
    // int nunca puede ser null, siempre vale 0 por defecto
    private Integer id;

    // @NotBlank valida que el campo no sea null, no este vacio
    @NotBlank(message = "El nombre es obligatorio")
    private String nombres;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellidos;

    @NotBlank(message = "El cargo es obligatorio")
    private String cargo;

    // @NotBlank no aplica a numeros, por eso el salario usa @NotNull y @Positive es para q no sea negativo
    @NotNull(message = "El salario es obligatorio")
    @Positive(message = "El salario debe ser mayor a cero")
    private Double salario;

    // Se guarda como texto simple ("Activo"/"Inactivo") en vez de un booleano
    @NotBlank(message = "El estado es obligatorio")
    private String estado;
}
