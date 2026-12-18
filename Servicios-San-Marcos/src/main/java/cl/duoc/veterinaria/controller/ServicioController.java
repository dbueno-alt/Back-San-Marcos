package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.model.Servicio;
import cl.duoc.veterinaria.repository.ServicioRepository;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/servicios")
public class ServicioController {
  private final ServicioRepository repository;
  public ServicioController(ServicioRepository repository) { this.repository = repository; }
  @GetMapping public List<Servicio> listar(@RequestParam(required = false) String categoria) {
    return categoria == null || categoria.isBlank() ? repository.findAllByOrderByCategoriaAscNombreAsc()
      : repository.findByCategoriaIgnoreCaseOrderByNombreAsc(categoria.trim());
  }
  @GetMapping("/{codigo}") public Servicio buscar(@PathVariable String codigo) {
    return repository.findById(codigo).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Servicio no encontrado"));
  }
}
