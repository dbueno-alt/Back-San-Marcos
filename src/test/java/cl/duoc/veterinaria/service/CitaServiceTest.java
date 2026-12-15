package cl.duoc.veterinaria.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import cl.duoc.veterinaria.dto.CitaAdminRequest;
import cl.duoc.veterinaria.exception.RecursoNoEncontradoException;
import cl.duoc.veterinaria.model.Cita;
import cl.duoc.veterinaria.repository.CitaRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CitaServiceTest {
  private static final Long CITA_ID = 12L;
  private static final String CORREO_USUARIO = "cliente@ejemplo.cl";

  @Mock
  private CitaRepository repository;

  private CitaService service;

  @BeforeEach
  void prepararServicio() {
    service = new CitaService(repository);
  }

  @Test
  void guardarAsignaPropietarioYEstadoInicial() {
    Cita cita = crearCita();
    cita.setId(CITA_ID);
    cita.setCorreoUsuario("otro@ejemplo.cl");
    cita.setEstado("ATENDIDA");
    cita.setArchivada(true);
    cita.setObservaciones("No debe conservarse al crear");
    when(repository.save(cita)).thenReturn(cita);

    Cita guardada = service.guardar(cita, CORREO_USUARIO);

    assertSame(cita, guardada);
    assertNull(guardada.getId());
    assertEquals(CORREO_USUARIO, guardada.getCorreoUsuario());
    assertEquals("SOLICITADA", guardada.getEstado());
    assertFalse(guardada.isArchivada());
    assertNull(guardada.getObservaciones());
    verify(repository).save(cita);
  }

  @Test
  void listarTodasDevuelveCitasOrdenadasPorElRepositorio() {
    List<Cita> citas = List.of(crearCita());
    when(repository.findAllByOrderByFechaHoraDesc()).thenReturn(citas);

    assertSame(citas, service.listarTodas());

    verify(repository).findAllByOrderByFechaHoraDesc();
  }

  @Test
  void actualizarModificaSoloLosDatosEditablesDeUnaCitaPropia() {
    Cita actual = crearCita();
    actual.setObservaciones("Nota interna del equipo");
    Cita cambios = crearCita();
    cambios.setNombreMascota("Luna");
    cambios.setEspecie("Gato");
    cambios.setFechaHora(LocalDateTime.now().plusDays(4));
    cambios.setMotivo("Vacunación anual");
    cambios.setRecordatorioSolicitado(true);
    cambios.setCorreoUsuario("otra-persona@ejemplo.cl");
    cambios.setEstado("ATENDIDA");
    cambios.setArchivada(true);
    cambios.setObservaciones("Intento de modificar una nota interna");
    when(repository.findByIdAndCorreoUsuario(CITA_ID, CORREO_USUARIO)).thenReturn(Optional.of(actual));
    when(repository.save(actual)).thenReturn(actual);

    Cita actualizada = service.actualizar(CITA_ID, CORREO_USUARIO, cambios);

    assertSame(actual, actualizada);
    assertEquals("Luna", actualizada.getNombreMascota());
    assertEquals("Gato", actualizada.getEspecie());
    assertEquals(cambios.getFechaHora(), actualizada.getFechaHora());
    assertEquals("Vacunación anual", actualizada.getMotivo());
    assertTrue(actualizada.isRecordatorioSolicitado());
    assertEquals(CORREO_USUARIO, actualizada.getCorreoUsuario());
    assertEquals("SOLICITADA", actualizada.getEstado());
    assertFalse(actualizada.isArchivada());
    assertEquals("Nota interna del equipo", actualizada.getObservaciones());
    verify(repository).save(actual);
  }

  @Test
  void actualizarRechazaUnaCitaArchivada() {
    Cita archivada = crearCita();
    archivada.setArchivada(true);
    when(repository.findByIdAndCorreoUsuario(CITA_ID, CORREO_USUARIO)).thenReturn(Optional.of(archivada));

    assertThrows(RecursoNoEncontradoException.class,
      () -> service.actualizar(CITA_ID, CORREO_USUARIO, crearCita()));

    verify(repository, never()).save(archivada);
  }

  @Test
  void listarPorUsuarioConsultaSoloCitasActivasDelCorreoSolicitado() {
    List<Cita> citas = List.of(crearCita());
    when(repository.findByCorreoUsuarioAndArchivadaFalseOrderByFechaHoraDesc(CORREO_USUARIO))
      .thenReturn(citas);

    assertSame(citas, service.listarPorUsuario(CORREO_USUARIO));

    verify(repository).findByCorreoUsuarioAndArchivadaFalseOrderByFechaHoraDesc(CORREO_USUARIO);
  }

  @Test
  void listarArchivadasPorUsuarioConsultaElHistorialDelCorreoSolicitado() {
    List<Cita> historial = List.of(crearCita());
    when(repository.findByCorreoUsuarioAndArchivadaTrueOrderByFechaHoraDesc(CORREO_USUARIO))
      .thenReturn(historial);

    assertSame(historial, service.listarArchivadasPorUsuario(CORREO_USUARIO));

    verify(repository).findByCorreoUsuarioAndArchivadaTrueOrderByFechaHoraDesc(CORREO_USUARIO);
  }

  @Test
  void actualizarEstadoAdminArchivaUnaCitaAtendida() {
    Cita cita = crearCita();
    when(repository.findById(CITA_ID)).thenReturn(Optional.of(cita));
    when(repository.save(cita)).thenReturn(cita);

    Cita actualizada = service.actualizarEstadoAdmin(CITA_ID, "ATENDIDA");

    assertEquals("ATENDIDA", actualizada.getEstado());
    assertTrue(actualizada.isArchivada());
    verify(repository).save(cita);
  }

  @Test
  void actualizarEstadoAdminArchivaUnaCitaCancelada() {
    Cita cita = crearCita();
    when(repository.findById(CITA_ID)).thenReturn(Optional.of(cita));
    when(repository.save(cita)).thenReturn(cita);

    Cita actualizada = service.actualizarEstadoAdmin(CITA_ID, "CANCELADA");

    assertEquals("CANCELADA", actualizada.getEstado());
    assertTrue(actualizada.isArchivada());
    verify(repository).save(cita);
  }

  @Test
  void actualizarEstadoAdminMantieneActivaUnaCitaSolicitada() {
    Cita cita = crearCita();
    when(repository.findById(CITA_ID)).thenReturn(Optional.of(cita));
    when(repository.save(cita)).thenReturn(cita);

    Cita actualizada = service.actualizarEstadoAdmin(CITA_ID, "SOLICITADA");

    assertEquals("SOLICITADA", actualizada.getEstado());
    assertFalse(actualizada.isArchivada());
  }

  @Test
  void actualizarEstadoAdminRechazaUnaCitaInexistente() {
    when(repository.findById(CITA_ID)).thenReturn(Optional.empty());

    assertThrows(RecursoNoEncontradoException.class,
      () -> service.actualizarEstadoAdmin(CITA_ID, "ATENDIDA"));

    verify(repository, never()).save(any(Cita.class));
  }

  @Test
  void actualizarAdminCopiaLosCamposAdministrativos() {
    Cita cita = crearCita();
    LocalDateTime nuevaFecha = LocalDateTime.now().plusDays(2);
    CitaAdminRequest cambios = new CitaAdminRequest(
      "Milo", "Perro", nuevaFecha, "Control", "Revisar alergia");
    when(repository.findById(CITA_ID)).thenReturn(Optional.of(cita));
    when(repository.save(cita)).thenReturn(cita);

    Cita actualizada = service.actualizarAdmin(CITA_ID, cambios);

    assertEquals("Milo", actualizada.getNombreMascota());
    assertEquals("Perro", actualizada.getEspecie());
    assertEquals(nuevaFecha, actualizada.getFechaHora());
    assertEquals("Control", actualizada.getMotivo());
    assertEquals("Revisar alergia", actualizada.getObservaciones());
  }

  @Test
  void actualizarAdminRechazaUnaCitaInexistente() {
    CitaAdminRequest cambios = new CitaAdminRequest(
      "Milo", "Perro", LocalDateTime.now().plusDays(2), "Control", "Revisar alergia");
    when(repository.findById(CITA_ID)).thenReturn(Optional.empty());

    assertThrows(RecursoNoEncontradoException.class,
      () -> service.actualizarAdmin(CITA_ID, cambios));

    verify(repository, never()).save(any(Cita.class));
  }

  @Test
  void registrarAtencionMedicaGuardaAtencionYArchivaLaCita() {
    Cita cita = crearCita();
    when(repository.findById(CITA_ID)).thenReturn(Optional.of(cita));
    when(repository.save(cita)).thenReturn(cita);

    Cita atendida = service.registrarAtencionMedica(
      CITA_ID, "vet@ejemplo.cl", "Dermatitis", "Aplicar tratamiento", "Crema tópica");

    assertEquals("Dermatitis", atendida.getDiagnostico());
    assertEquals("Aplicar tratamiento", atendida.getIndicaciones());
    assertEquals("Crema tópica", atendida.getReceta());
    assertEquals("vet@ejemplo.cl", atendida.getVeterinarioAtiende());
    assertEquals("ATENDIDA", atendida.getEstado());
    assertTrue(atendida.isArchivada());
    verify(repository).save(cita);
  }

  @Test
  void registrarAtencionMedicaRechazaUnaCitaInexistente() {
    when(repository.findById(CITA_ID)).thenReturn(Optional.empty());

    assertThrows(RecursoNoEncontradoException.class,
      () -> service.registrarAtencionMedica(
        CITA_ID, "vet@ejemplo.cl", "Dermatitis", "Aplicar tratamiento", "Crema tópica"));

    verify(repository, never()).save(any(Cita.class));
  }

  @Test
  void buscarFallaCuandoLaCitaNoPerteneceAlUsuario() {
    when(repository.findByIdAndCorreoUsuario(CITA_ID, CORREO_USUARIO)).thenReturn(Optional.empty());

    assertThrows(RecursoNoEncontradoException.class,
      () -> service.buscar(CITA_ID, CORREO_USUARIO));
  }

  @Test
  void buscarDevuelveLaCitaPropia() {
    Cita cita = crearCita();
    when(repository.findByIdAndCorreoUsuario(CITA_ID, CORREO_USUARIO)).thenReturn(Optional.of(cita));

    assertSame(cita, service.buscar(CITA_ID, CORREO_USUARIO));

    verify(repository).findByIdAndCorreoUsuario(CITA_ID, CORREO_USUARIO);
  }

  @Test
  void actualizarRechazaUnaCitaQueNoPerteneceAlUsuario() {
    when(repository.findByIdAndCorreoUsuario(CITA_ID, CORREO_USUARIO)).thenReturn(Optional.empty());

    assertThrows(RecursoNoEncontradoException.class,
      () -> service.actualizar(CITA_ID, CORREO_USUARIO, crearCita()));

    verify(repository, never()).save(any(Cita.class));
  }

  @Test
  void archivarRechazaUnaCitaQueNoPerteneceAlUsuario() {
    when(repository.findByIdAndCorreoUsuario(CITA_ID, CORREO_USUARIO)).thenReturn(Optional.empty());

    assertThrows(RecursoNoEncontradoException.class,
      () -> service.archivar(CITA_ID, CORREO_USUARIO));

    verify(repository, never()).save(any(Cita.class));
  }

  @Test
  void archivarMarcaComoArchivadaLaCitaPropia() {
    Cita cita = crearCita();
    when(repository.findByIdAndCorreoUsuario(CITA_ID, CORREO_USUARIO)).thenReturn(Optional.of(cita));
    when(repository.save(cita)).thenReturn(cita);

    service.archivar(CITA_ID, CORREO_USUARIO);

    assertTrue(cita.isArchivada());
    verify(repository).save(cita);
  }

  private Cita crearCita() {
    Cita cita = new Cita();
    cita.setId(CITA_ID);
    cita.setCorreoUsuario(CORREO_USUARIO);
    cita.setNombreMascota("Nube");
    cita.setEspecie("Perro");
    cita.setFechaHora(LocalDateTime.now().plusDays(1));
    cita.setMotivo("Control preventivo");
    cita.setEstado("SOLICITADA");
    cita.setArchivada(false);
    cita.setRecordatorioSolicitado(false);
    return cita;
  }
}
