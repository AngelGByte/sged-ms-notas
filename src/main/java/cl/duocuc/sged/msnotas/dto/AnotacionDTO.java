package cl.duocuc.sged.msnotas.dto;

import cl.duocuc.sged.msnotas.entity.Anotacion;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

public class AnotacionDTO {

    @Data
    public static class Request {
        @NotNull private Long estudianteId;
        @NotNull private Long docenteId;
        @NotBlank private String descripcion;
        @NotNull private Anotacion.TipoAnotacion tipo;
        @NotNull private LocalDate fecha;
    }

    @Data
    public static class Response {
        private Long id;
        private Long estudianteId;
        private Long docenteId;
        private String descripcion;
        private Anotacion.TipoAnotacion tipo;
        private LocalDate fecha;
    }
}
