package com.posta.medica.service;

import com.posta.medica.dto.AtencionDTO;
import com.posta.medica.model.Atencion;
import com.posta.medica.repository.AtencionRepository;
import lombok.RequiredArgsConstructor;
import lombok.NonNull;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AtencionService {

    private final AtencionRepository atencionRepository;

    public List<AtencionDTO> getAllAtenciones() {
        return atencionRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
    }

    @SuppressWarnings("null")
    public AtencionDTO createAtencion(@NonNull AtencionDTO atencionDTO) {
        Atencion atencion = convertToEntity(atencionDTO);
        Atencion savedAtencion = atencionRepository.save(atencion);
        return convertToDto(Objects.requireNonNull(savedAtencion));
    }

    public Optional<AtencionDTO> updateAtencion(@NonNull Long id, @NonNull AtencionDTO atencionDTO) {
        return atencionRepository.findById(id)
                .map(existingAtencion -> {
                    existingAtencion.setNombrePaciente(atencionDTO.getNombrePaciente());
                    existingAtencion.setApellidoPaciente(atencionDTO.getApellidoPaciente());
                    existingAtencion.setNombreMedico(atencionDTO.getNombreMedico());
                    existingAtencion.setApellidoMedico(atencionDTO.getApellidoMedico());
                    existingAtencion.setFechaAtencion(atencionDTO.getFechaAtencion());
                    existingAtencion.setReferencia(atencionDTO.getReferencia());
                    Atencion updatedAtencion = atencionRepository.save(existingAtencion);
                    return convertToDto(Objects.requireNonNull(updatedAtencion));
                });
    }

    public boolean deleteAtencion(@NonNull Long id) {
        if (atencionRepository.existsById(id)) {
            atencionRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<AtencionDTO> getHistorialPaciente(@NonNull String nombrePaciente, @NonNull String apellidoPaciente) {
        return atencionRepository.findByNombrePacienteAndApellidoPacienteOrderByFechaAtencionDesc(nombrePaciente, apellidoPaciente)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<AtencionDTO> getAtencionesPorRango(@NonNull LocalDate fechaInicio, @NonNull LocalDate fechaFin) {
        return atencionRepository.findByFechaAtencionBetween(fechaInicio, fechaFin)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private AtencionDTO convertToDto(@NonNull Atencion atencion) {
        return new AtencionDTO(
                atencion.getId(),
                atencion.getNombrePaciente(),
                atencion.getApellidoPaciente(),
                atencion.getNombreMedico(),
                atencion.getApellidoMedico(),
                atencion.getFechaAtencion(),
                atencion.getReferencia()
        );
    }

    private Atencion convertToEntity(@NonNull AtencionDTO dto) {
        Atencion atencion = new Atencion();
        atencion.setNombrePaciente(dto.getNombrePaciente());
        atencion.setApellidoPaciente(dto.getApellidoPaciente());
        atencion.setNombreMedico(dto.getNombreMedico());
        atencion.setApellidoMedico(dto.getApellidoMedico());
        atencion.setFechaAtencion(dto.getFechaAtencion());
        atencion.setReferencia(dto.getReferencia());
        return atencion;
    }
}
