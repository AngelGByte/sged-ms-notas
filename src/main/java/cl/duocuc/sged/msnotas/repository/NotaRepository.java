package cl.duocuc.sged.msnotas.repository;

import cl.duocuc.sged.msnotas.entity.Nota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

// PATRÓN: Repository Pattern
@Repository
public interface NotaRepository extends JpaRepository<Nota, Long> {

    List<Nota> findByEstudianteId(Long estudianteId);

    List<Nota> findByCursoId(Long cursoId);

    List<Nota> findByEstudianteIdAndAsignatura(Long estudianteId, String asignatura);

    List<Nota> findByEstudianteIdAndAnio(Long estudianteId, Integer anio);

    @Query("SELECT AVG(n.calificacion) FROM Nota n WHERE n.estudianteId = :estudianteId AND n.asignatura = :asignatura")
    Double calcularPromedioPorAsignatura(Long estudianteId, String asignatura);

    @Query("SELECT AVG(n.calificacion) FROM Nota n WHERE n.estudianteId = :estudianteId AND n.anio = :anio")
    Double calcularPromedioAnual(Long estudianteId, Integer anio);
}
