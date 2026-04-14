package com.posta.medica.controller;

import com.posta.medica.dto.AtencionDTO;
import com.posta.medica.service.AtencionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/atenciones")
@RequiredArgsConstructor
public class AtencionController {

    private final AtencionService atencionService;

    @GetMapping
    public ResponseEntity<List<AtencionDTO>> getAllAtenciones() {
        List<AtencionDTO> atenciones = atencionService.getAllAtenciones();
        return ResponseEntity.ok(atenciones);
    }

    @PostMapping
    public ResponseEntity<AtencionDTO> createAtencion(@Valid @RequestBody AtencionDTO atencionDTO) {
        AtencionDTO createdAtencion = atencionService.createAtencion(atencionDTO);
        return new ResponseEntity<>(createdAtencion, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AtencionDTO> updateAtencion(@PathVariable Long id, @Valid @RequestBody AtencionDTO atencionDTO) {
        return atencionService.updateAtencion(id, atencionDTO)
                .map(atencion -> new ResponseEntity<>(atencion, HttpStatus.CREATED)) // 201
                .orElse(new ResponseEntity<>(HttpStatus.BAD_REQUEST)); // 400
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAtencion(@PathVariable Long id) {
        if (atencionService.deleteAtencion(id)) {
            return ResponseEntity.noContent().build(); // 204
        } else {
            return ResponseEntity.notFound().build(); // 404
        }
    }

    @GetMapping("/historial")
    public ResponseEntity<List<AtencionDTO>> getHistorialPaciente(
            @RequestParam String nombrePaciente,
            @RequestParam String apellidoPaciente) {
        List<AtencionDTO> historial = atencionService.getHistorialPaciente(nombrePaciente, apellidoPaciente);
        if (historial.isEmpty()) {
            return ResponseEntity.notFound().build(); // 404
        }
        return ResponseEntity.ok(historial);
    }

    @GetMapping("/rango")
    public ResponseEntity<List<AtencionDTO>> getAtencionesPorRango(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {
        if (fechaInicio.isAfter(fechaFin)) {
            return ResponseEntity.badRequest().build(); // 400
        }
        List<AtencionDTO> atenciones = atencionService.getAtencionesPorRango(fechaInicio, fechaFin);
        if (atenciones.isEmpty()) {
            return ResponseEntity.notFound().build(); // 404
        }
        return ResponseEntity.ok(atenciones);
    }
}
