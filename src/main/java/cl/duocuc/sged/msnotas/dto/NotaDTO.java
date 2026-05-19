package cl.duocuc.sged.msnotas.dto;

import cl.duocuc.sged.msnotas.entity.Nota;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

public class NotaDTO {

    @Data
    public static class Request {
        @NotNull private Long estudianteId;
        @NotNull private Long docenteId;
        @NotNull private Long cursoId;
        @NotBlank private String asignatura;
        @NotBlank private String tipoEvaluacion;
        @NotNull @DecimalMin("1.0") @DecimalMax("7.0") private Double calificacion;
        @NotNull private LocalDate fecha;
        private String observacion;
        private Nota.Semestre semestre;
        private Integer anio;
    }

    @Data
    public static class Response {
        private Long id;
        private Long estudianteId;
        private Long docenteId;
        private Long cursoId;
        private String asignatura;
        private String tipoEvaluacion;
        private Double calificacion;
        private LocalDate fecha;
        private String observacion;
        private Nota.Semestre semestre;
        private Integer anio;
    }

    @Data
    public static class PromedioResponse {
        private Long estudianteId;
        private String asignatura;
        private Double promedio;
        private String estado; // "Aprobado" / "Reprobado"

        public PromedioResponse(Long estudianteId, String asignatura, Double promedio) {
            this.estudianteId = estudianteId;
            this.asignatura = asignatura;
            this.promedio = promedio != null ? Math.round(promedio * 10.0) / 10.0 : 0.0;
            this.estado = (promedio != null && promedio >= 4.0) ? "Aprobado" : "Reprobado";
        }
    }
}
