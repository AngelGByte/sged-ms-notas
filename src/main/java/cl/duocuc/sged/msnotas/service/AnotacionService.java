package cl.duocuc.sged.msnotas.service;

import cl.duocuc.sged.msnotas.dto.AnotacionDTO;
import cl.duocuc.sged.msnotas.entity.Anotacion;
import cl.duocuc.sged.msnotas.repository.AnotacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AnotacionService {

    @Autowired
    private AnotacionRepository anotacionRepository;

    public AnotacionDTO.Response registrar(AnotacionDTO.Request request) {
        Anotacion anotacion = Anotacion.builder()
                .estudianteId(request.getEstudianteId())
                .docenteId(request.getDocenteId())
                .descripcion(request.getDescripcion())
                .tipo(request.getTipo())
                .fecha(request.getFecha())
                .build();
        return toResponse(anotacionRepository.save(anotacion));
    }

    public List<AnotacionDTO.Response> listarPorEstudiante(Long estudianteId) {
        return anotacionRepository.findByEstudianteId(estudianteId)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<AnotacionDTO.Response> listarPorTipo(Long estudianteId, Anotacion.TipoAnotacion tipo) {
        return anotacionRepository.findByEstudianteIdAndTipo(estudianteId, tipo)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public void eliminar(Long id) {
        anotacionRepository.deleteById(id);
    }

    private AnotacionDTO.Response toResponse(Anotacion a) {
        AnotacionDTO.Response r = new AnotacionDTO.Response();
        r.setId(a.getId());
        r.setEstudianteId(a.getEstudianteId());
        r.setDocenteId(a.getDocenteId());
        r.setDescripcion(a.getDescripcion());
        r.setTipo(a.getTipo());
        r.setFecha(a.getFecha());
        return r;
    }
}
