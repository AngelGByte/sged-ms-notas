package cl.duocuc.sged.msnotas.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "anotaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Anotacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false)
    private Long estudianteId;

    @NotNull
    @Column(nullable = false)
    private Long docenteId;

    @NotBlank
    @Column(nullable = false, length = 500)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoAnotacion tipo;

    @NotNull
    @Column(nullable = false)
    private LocalDate fecha;

    public enum TipoAnotacion {
        POSITIVA, NEGATIVA, INFORMATIVA
    }
}
