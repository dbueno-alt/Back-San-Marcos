package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.dto.CitaAdminRequest;
import cl.duoc.veterinaria.dto.EstadoCitaRequest;
import cl.duoc.veterinaria.model.Cita;
import cl.duoc.veterinaria.service.CitaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin/citas")
@Tag(name = "Administración de citas", description = "Gestión de citas para los roles ADMIN y RECEPCIONISTA.")
public class CitaAdminController {
  private final CitaService service;

  public CitaAdminController(CitaService service) {
    this.service = service;
  }

  @GetMapping
  @Operation(summary = "Listar todas las citas", description = "Devuelve las citas registradas para la gestión de la clínica.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Citas obtenidas."),
    @ApiResponse(responseCode = "401", description = "Falta un token de acceso válido."),
    @ApiResponse(responseCode = "403", description = "El rol no puede administrar citas.")
  })
  public List<Cita> listarTodas() {
    return service.listarTodas();
  }

  @PutMapping("/{id}/estado")
  @Operation(summary = "Cambiar el estado de una cita", description = "Actualiza el estado y archiva cuando corresponde.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Estado de cita actualizado."),
    @ApiResponse(responseCode = "400", description = "El estado enviado no está permitido."),
    @ApiResponse(responseCode = "401", description = "Falta un token de acceso válido."),
    @ApiResponse(responseCode = "403", description = "El rol no puede administrar citas."),
    @ApiResponse(responseCode = "404", description = "No existe la cita indicada.")
  })
  public Cita actualizarEstado(@PathVariable Long id,
      @Valid @RequestBody EstadoCitaRequest solicitud) {
    return service.actualizarEstadoAdmin(id, solicitud.estado());
  }

  @PutMapping("/{id}")
  @Operation(summary = "Corregir datos de una cita", description = "Permite actualizar datos de mascota, fecha, motivo y observaciones.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Cita actualizada."),
    @ApiResponse(responseCode = "400", description = "Los datos enviados no cumplen las validaciones."),
    @ApiResponse(responseCode = "401", description = "Falta un token de acceso válido."),
    @ApiResponse(responseCode = "403", description = "El rol no puede administrar citas."),
    @ApiResponse(responseCode = "404", description = "No existe la cita indicada.")
  })
  public Cita actualizar(@PathVariable Long id,
      @Valid @RequestBody CitaAdminRequest datos) {
    return service.actualizarAdmin(id, datos);
  }
}
