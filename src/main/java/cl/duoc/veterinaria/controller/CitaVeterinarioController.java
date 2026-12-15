package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.dto.AtencionMedicaRequest;
import cl.duoc.veterinaria.model.Cita;
import cl.duoc.veterinaria.service.CitaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/veterinario/citas")
@Tag(name = "Atención veterinaria", description = "Agenda clínica y registro de atenciones para VETERINARIO y ADMIN.")
public class CitaVeterinarioController {
  private final CitaService service;

  public CitaVeterinarioController(CitaService service) {
    this.service = service;
  }

  @GetMapping
  @Operation(summary = "Consultar agenda clínica", description = "Devuelve las citas disponibles para la atención de la clínica.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Agenda clínica obtenida."),
    @ApiResponse(responseCode = "401", description = "Falta un token de acceso válido."),
    @ApiResponse(responseCode = "403", description = "El rol no puede consultar la agenda clínica.")
  })
  public List<Cita> listarAgendaClinica() {
    return service.listarTodas();
  }

  @PutMapping("/{id}/atencion")
  @Operation(summary = "Registrar atención médica", description = "Guarda diagnóstico, indicaciones y receta; luego archiva la cita como atendida.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Atención registrada."),
    @ApiResponse(responseCode = "400", description = "Faltan datos de atención o exceden el largo permitido."),
    @ApiResponse(responseCode = "401", description = "Falta un token de acceso válido."),
    @ApiResponse(responseCode = "403", description = "El rol no puede registrar atenciones clínicas."),
    @ApiResponse(responseCode = "404", description = "No existe la cita indicada.")
  })
  public Cita registrarAtencion(@PathVariable Long id,
      @Valid @RequestBody AtencionMedicaRequest solicitud,
      Authentication auth) {
    return service.registrarAtencionMedica(
      id,
      auth.getName(),
      solicitud.diagnostico(),
      solicitud.indicaciones(),
      solicitud.receta()
    );
  }
}
