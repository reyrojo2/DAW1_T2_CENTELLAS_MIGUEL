package com.posta.medica.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "atencion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Atencion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del paciente es obligatorio")
    @Size(max = 50, message = "El nombre del paciente no puede tener más de 50 caracteres")
    @Column(nullable = false, length = 50)
    private String nombrePaciente;

    @NotBlank(message = "El apellido del paciente es obligatorio")
    @Size(max = 50, message = "El apellido del paciente no puede tener más de 50 caracteres")
    @Column(nullable = false, length = 50)
    private String apellidoPaciente;

    @NotBlank(message = "El nombre del médico es obligatorio")
    @Size(max = 50, message = "El nombre del médico no puede tener más de 50 caracteres")
    @Column(nullable = false, length = 50)
    private String nombreMedico;

    @NotBlank(message = "El apellido del médico es obligatorio")
    @Size(max = 50, message = "El apellido del médico no puede tener más de 50 caracteres")
    @Column(nullable = false, length = 50)
    private String apellidoMedico;

    @NotNull(message = "La fecha de atención es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaAtencion;

    @Size(max = 255, message = "La referencia no puede tener más de 255 caracteres")
    @Column(length = 255)
    private String referencia;
}
