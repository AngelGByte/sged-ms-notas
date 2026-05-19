package cl.duocuc.sged.msnotas.controller;

import cl.duocuc.sged.msnotas.dto.NotaDTO;
import cl.duocuc.sged.msnotas.service.NotaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notas")
@Tag(name = "Notas", description = "Gestión de calificaciones de estudiantes")
@SecurityRequirement(name = "Bearer Authentication")
@CrossOrigin(origins = "*")
public class NotaController {

    @Autowired
    private NotaService notaService;

    @PostMapping
    @Operation(summary = "Registrar una nota")
    public ResponseEntity<NotaDTO.Response> registrar(@Valid @RequestBody NotaDTO.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(notaService.registrar(request));
    }

    @GetMapping("/estudiante/{estudianteId}")
    @Operation(summary = "Listar notas por estudiante")
    public ResponseEntity<List<NotaDTO.Response>> listarPorEstudiante(@PathVariable Long estudianteId) {
        return ResponseEntity.ok(notaService.listarPorEstudiante(estudianteId));
    }

    @GetMapping("/curso/{cursoId}")
    @Operation(summary = "Listar notas por curso")
    public ResponseEntity<List<NotaDTO.Response>> listarPorCurso(@PathVariable Long cursoId) {
        return ResponseEntity.ok(notaService.listarPorCurso(cursoId));
    }

    @GetMapping("/promedio/{estudianteId}/{asignatura}")
    @Operation(summary = "Calcular promedio por asignatura")
    public ResponseEntity<NotaDTO.PromedioResponse> promedioPorAsignatura(
            @PathVariable Long estudianteId,
            @PathVariable String asignatura) {
        return ResponseEntity.ok(notaService.calcularPromedio(estudianteId, asignatura));
    }

    @GetMapping("/promedio-anual/{estudianteId}/{anio}")
    @Operation(summary = "Calcular promedio anual del estudiante")
    public ResponseEntity<NotaDTO.PromedioResponse> promedioAnual(
            @PathVariable Long estudianteId,
            @PathVariable Integer anio) {
        return ResponseEntity.ok(notaService.calcularPromedioAnual(estudianteId, anio));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar nota")
    public ResponseEntity<NotaDTO.Response> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody NotaDTO.Request request) {
        return ResponseEntity.ok(notaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar nota")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        notaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
