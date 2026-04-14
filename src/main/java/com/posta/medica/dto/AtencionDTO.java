package com.posta.medica.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtencionDTO {

    private Long id;

    @NotBlank(message = "nombrePaciente es obligatorio")
    private String nombrePaciente;

    @NotBlank(message = "apellidoPaciente es obligatorio")
    private String apellidoPaciente;

    @NotBlank(message = "nombreMedico es obligatorio")
    private String nombreMedico;

    @NotBlank(message = "apellidoMedico es obligatorio")
    private String apellidoMedico;

    @NotNull(message = "fechaAtencion es obligatoria")
    private LocalDate fechaAtencion;

    private String referencia;
}
