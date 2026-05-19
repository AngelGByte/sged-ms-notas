package cl.duocuc.sged.msnotas.repository;

import cl.duocuc.sged.msnotas.entity.Anotacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnotacionRepository extends JpaRepository<Anotacion, Long> {

    List<Anotacion> findByEstudianteId(Long estudianteId);

    List<Anotacion> findByEstudianteIdAndTipo(Long estudianteId, Anotacion.TipoAnotacion tipo);

    List<Anotacion> findByDocenteId(Long docenteId);
}
