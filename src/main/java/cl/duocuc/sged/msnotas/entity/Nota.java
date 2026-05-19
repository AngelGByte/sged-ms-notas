package cl.duocuc.sged.msnotas.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "notas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Nota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false)
    private Long estudianteId;

    @NotNull
    @Column(nullable = false)
    private Long docenteId;

    @NotNull
    @Column(nullable = false)
    private Long cursoId;

    @NotBlank
    @Column(nullable = false)
    private String asignatura;

    @NotBlank
    @Column(nullable = false)
    private String tipoEvaluacion; // "Prueba", "Tarea", "Control", "Examen"

    @NotNull
    @DecimalMin("1.0") @DecimalMax("7.0")
    @Column(nullable = false)
    private Double calificacion;

    @NotNull
    @Column(nullable = false)
    private LocalDate fecha;

    @Column
    private String observacion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private Semestre semestre = Semestre.PRIMERO;

    @Column(nullable = false)
    @Builder.Default
    private Integer anio = 2024;

    public enum Semestre {
        PRIMERO, SEGUNDO
    }
}
