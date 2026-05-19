package cl.duocuc.sged.msnotas;

import cl.duocuc.sged.msnotas.dto.NotaDTO;
import cl.duocuc.sged.msnotas.entity.Nota;
import cl.duocuc.sged.msnotas.repository.NotaRepository;
import cl.duocuc.sged.msnotas.service.NotaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotaServiceTest {

    @Mock
    private NotaRepository notaRepository;

    @InjectMocks
    private NotaService notaService;

    private Nota notaMock;
    private NotaDTO.Request requestMock;

    @BeforeEach
    void setUp() {
        notaMock = Nota.builder()
                .id(1L)
                .estudianteId(10L)
                .docenteId(5L)
                .cursoId(2L)
                .asignatura("Matemáticas")
                .tipoEvaluacion("Prueba")
                .calificacion(6.0)
                .fecha(LocalDate.now())
                .semestre(Nota.Semestre.PRIMERO)
                .anio(2024)
                .build();

        requestMock = new NotaDTO.Request();
        requestMock.setEstudianteId(10L);
        requestMock.setDocenteId(5L);
        requestMock.setCursoId(2L);
        requestMock.setAsignatura("Matemáticas");
        requestMock.setTipoEvaluacion("Prueba");
        requestMock.setCalificacion(6.0);
        requestMock.setFecha(LocalDate.now());
    }

    @Test
    void registrar_deberiaGuardarNota() {
        when(notaRepository.save(any(Nota.class))).thenReturn(notaMock);

        NotaDTO.Response response = notaService.registrar(requestMock);

        assertNotNull(response);
        assertEquals(6.0, response.getCalificacion());
        assertEquals("Matemáticas", response.getAsignatura());
        verify(notaRepository, times(1)).save(any(Nota.class));
    }

    @Test
    void listarPorEstudiante_deberiaRetornarListaCorrecta() {
        when(notaRepository.findByEstudianteId(10L)).thenReturn(List.of(notaMock));

        List<NotaDTO.Response> resultado = notaService.listarPorEstudiante(10L);

        assertEquals(1, resultado.size());
        assertEquals(10L, resultado.get(0).getEstudianteId());
    }

    @Test
    void calcularPromedio_deberiaRetornarPromedioAprobado() {
        when(notaRepository.calcularPromedioPorAsignatura(10L, "Matemáticas")).thenReturn(5.5);

        NotaDTO.PromedioResponse resultado = notaService.calcularPromedio(10L, "Matemáticas");

        assertNotNull(resultado);
        assertEquals("Aprobado", resultado.getEstado());
        assertEquals(5.5, resultado.getPromedio());
    }

    @Test
    void calcularPromedio_deberiaRetornarPromedioReprobado() {
        when(notaRepository.calcularPromedioPorAsignatura(10L, "Historia")).thenReturn(3.5);

        NotaDTO.PromedioResponse resultado = notaService.calcularPromedio(10L, "Historia");

        assertEquals("Reprobado", resultado.getEstado());
    }

    @Test
    void actualizar_deberiaModificarNota() {
        when(notaRepository.findById(1L)).thenReturn(Optional.of(notaMock));
        when(notaRepository.save(any())).thenReturn(notaMock);

        requestMock.setCalificacion(7.0);
        NotaDTO.Response resultado = notaService.actualizar(1L, requestMock);

        assertNotNull(resultado);
        verify(notaRepository).save(any(Nota.class));
    }

    @Test
    void actualizar_deberiaLanzarExcepcion_cuandoNoExiste() {
        when(notaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> notaService.actualizar(99L, requestMock));
    }
}
