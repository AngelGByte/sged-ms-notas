package cl.duocuc.sged.msnotas.controller;

import cl.duocuc.sged.msnotas.dto.AnotacionDTO;
import cl.duocuc.sged.msnotas.entity.Anotacion;
import cl.duocuc.sged.msnotas.service.AnotacionService;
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
@RequestMapping("/api/anotaciones")
@Tag(name = "Anotaciones", description = "Registro de anotaciones de estudiantes en hoja de vida")
@SecurityRequirement(name = "Bearer Authentication")
@CrossOrigin(origins = "*")
public class AnotacionController {

    @Autowired
    private AnotacionService anotacionService;

    @PostMapping
    @Operation(summary = "Registrar una anotación")
    public ResponseEntity<AnotacionDTO.Response> registrar(@Valid @RequestBody AnotacionDTO.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(anotacionService.registrar(request));
    }

    @GetMapping("/estudiante/{estudianteId}")
    @Operation(summary = "Listar anotaciones por estudiante")
    public ResponseEntity<List<AnotacionDTO.Response>> listar(@PathVariable Long estudianteId) {
        return ResponseEntity.ok(anotacionService.listarPorEstudiante(estudianteId));
    }

    @GetMapping("/estudiante/{estudianteId}/tipo/{tipo}")
    @Operation(summary = "Listar anotaciones por tipo")
    public ResponseEntity<List<AnotacionDTO.Response>> listarPorTipo(
            @PathVariable Long estudianteId,
            @PathVariable Anotacion.TipoAnotacion tipo) {
        return ResponseEntity.ok(anotacionService.listarPorTipo(estudianteId, tipo));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar anotación")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        anotacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
