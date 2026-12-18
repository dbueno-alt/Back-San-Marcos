package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.dto.CitaClienteRequest;
import cl.duoc.veterinaria.model.Cita;
import cl.duoc.veterinaria.service.CitaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/citas")
@Tag(name = "Citas de clientes", description = "Operaciones de citas disponibles para el cliente autenticado.")
public class CitaController {
  private final CitaService service;

  public CitaController(CitaService service) {
    this.service = service;
  }

  @GetMapping
  @Operation(summary = "Listar citas activas", description = "Devuelve las citas no archivadas del usuario autenticado.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Citas activas obtenidas."),
    @ApiResponse(responseCode = "401", description = "Falta un token de acceso válido.")
  })
  public List<Cita> listar(Principal usuario) {
    return service.listarPorUsuario(usuario.getName());
  }

  @GetMapping("/historial")
  @Operation(summary = "Consultar historial", description = "Devuelve las citas archivadas del usuario autenticado.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Historial obtenido."),
    @ApiResponse(responseCode = "401", description = "Falta un token de acceso válido.")
  })
  public List<Cita> historial(Principal usuario) {
    return service.listarArchivadasPorUsuario(usuario.getName());
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar una cita", description = "Busca una cita que pertenezca al usuario autenticado.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Cita encontrada."),
    @ApiResponse(responseCode = "401", description = "Falta un token de acceso válido."),
    @ApiResponse(responseCode = "404", description = "La cita no existe o no pertenece al usuario.")
  })
  public Cita buscar(@PathVariable Long id, Principal usuario) {
    return service.buscar(id, usuario.getName());
  }

  @PostMapping
  @Operation(summary = "Registrar una cita", description = "Crea una cita futura asociada al usuario autenticado.")
  @ApiResponses({
    @ApiResponse(responseCode = "201", description = "Cita creada."),
    @ApiResponse(responseCode = "400", description = "Los datos no cumplen las validaciones."),
    @ApiResponse(responseCode = "401", description = "Falta un token de acceso válido.")
  })
  public ResponseEntity<Cita> crear(
      @Valid @RequestBody CitaClienteRequest solicitud, Principal usuario) {
    return ResponseEntity.status(HttpStatus.CREATED)
      .body(service.guardar(solicitud, usuario.getName()));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Actualizar una cita", description = "Modifica una cita activa que pertenezca al usuario autenticado.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Cita actualizada."),
    @ApiResponse(responseCode = "400", description = "Los datos editables no cumplen las validaciones."),
    @ApiResponse(responseCode = "401", description = "Falta un token de acceso válido."),
    @ApiResponse(responseCode = "404", description = "La cita no existe, no pertenece al usuario o ya está archivada.")
  })
  public Cita actualizar(@PathVariable Long id,
      @Valid @RequestBody CitaClienteRequest solicitud, Principal usuario) {
    return service.actualizar(id, usuario.getName(), solicitud);
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Archivar una cita", description = "Archiva una cita propia sin eliminarla del historial.")
  @ApiResponses({
    @ApiResponse(responseCode = "204", description = "Cita archivada."),
    @ApiResponse(responseCode = "401", description = "Falta un token de acceso válido."),
    @ApiResponse(responseCode = "404", description = "La cita no existe o no pertenece al usuario.")
  })
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void archivar(@PathVariable Long id, Principal usuario) {
    service.archivar(id, usuario.getName());
  }
}
