package com.posta.medica.repository;

import com.posta.medica.model.Atencion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AtencionRepository extends JpaRepository<Atencion, Long> {

    List<Atencion> findByNombrePacienteAndApellidoPacienteOrderByFechaAtencionDesc(String nombrePaciente, String apellidoPaciente);

    List<Atencion> findByFechaAtencionBetween(LocalDate fechaInicio, LocalDate fechaFin);
}
