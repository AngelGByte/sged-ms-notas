package cl.duocuc.sged.msnotas.service;

import cl.duocuc.sged.msnotas.dto.NotaDTO;
import cl.duocuc.sged.msnotas.entity.Nota;
import cl.duocuc.sged.msnotas.repository.NotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

// PATRÓN: Service Layer — lógica de negocio desacoplada del controlador
@Service
public class NotaService {

    @Autowired
    private NotaRepository notaRepository;

    public NotaDTO.Response registrar(NotaDTO.Request request) {
        Nota nota = Nota.builder()
                .estudianteId(request.getEstudianteId())
                .docenteId(request.getDocenteId())
                .cursoId(request.getCursoId())
                .asignatura(request.getAsignatura())
                .tipoEvaluacion(request.getTipoEvaluacion())
                .calificacion(request.getCalificacion())
                .fecha(request.getFecha())
                .observacion(request.getObservacion())
                .semestre(request.getSemestre() != null ? request.getSemestre() : Nota.Semestre.PRIMERO)
                .anio(request.getAnio() != null ? request.getAnio() : 2024)
                .build();

        return toResponse(notaRepository.save(nota));
    }

    public List<NotaDTO.Response> listarPorEstudiante(Long estudianteId) {
        return notaRepository.findByEstudianteId(estudianteId)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<NotaDTO.Response> listarPorCurso(Long cursoId) {
        return notaRepository.findByCursoId(cursoId)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public NotaDTO.PromedioResponse calcularPromedio(Long estudianteId, String asignatura) {
        Double promedio = notaRepository.calcularPromedioPorAsignatura(estudianteId, asignatura);
        return new NotaDTO.PromedioResponse(estudianteId, asignatura, promedio);
    }

    public NotaDTO.PromedioResponse calcularPromedioAnual(Long estudianteId, Integer anio) {
        Double promedio = notaRepository.calcularPromedioAnual(estudianteId, anio);
        return new NotaDTO.PromedioResponse(estudianteId, "General", promedio);
    }

    public NotaDTO.Response actualizar(Long id, NotaDTO.Request request) {
        Nota nota = notaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nota no encontrada con id: " + id));
        nota.setCalificacion(request.getCalificacion());
        nota.setObservacion(request.getObservacion());
        nota.setTipoEvaluacion(request.getTipoEvaluacion());
        return toResponse(notaRepository.save(nota));
    }

    public void eliminar(Long id) {
        notaRepository.deleteById(id);
    }

    private NotaDTO.Response toResponse(Nota nota) {
        NotaDTO.Response r = new NotaDTO.Response();
        r.setId(nota.getId());
        r.setEstudianteId(nota.getEstudianteId());
        r.setDocenteId(nota.getDocenteId());
        r.setCursoId(nota.getCursoId());
        r.setAsignatura(nota.getAsignatura());
        r.setTipoEvaluacion(nota.getTipoEvaluacion());
        r.setCalificacion(nota.getCalificacion());
        r.setFecha(nota.getFecha());
        r.setObservacion(nota.getObservacion());
        r.setSemestre(nota.getSemestre());
        r.setAnio(nota.getAnio());
        return r;
    }
}
