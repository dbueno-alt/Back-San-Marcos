package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.model.Servicio;
import cl.duoc.veterinaria.repository.ServicioRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/admin/servicios")
public class AdminServicioController {
  private final ServicioRepository repository;
  public AdminServicioController(ServicioRepository repository) { this.repository = repository; }
  @GetMapping public List<Servicio> listar() { return repository.findAllByOrderByCategoriaAscNombreAsc(); }
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public Servicio crear(@RequestBody Servicio servicio) {
    if (servicio.getCodigo() == null || servicio.getCodigo().isBlank() || servicio.getPrecio() == null || servicio.getPrecio() < 0)
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Código y precio válido son obligatorios");
    if (repository.existsById(servicio.getCodigo())) throw new ResponseStatusException(HttpStatus.CONFLICT, "El código ya existe");
    return repository.save(servicio);
  }
  @PutMapping("/{codigo}") public Servicio actualizar(@PathVariable String codigo, @RequestBody Servicio servicio) {
    if (!repository.existsById(codigo)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Servicio no encontrado");
    servicio.setCodigo(codigo);
    if (servicio.getPrecio() == null || servicio.getPrecio() < 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Precio inválido");
    return repository.save(servicio);
  }
  @DeleteMapping("/{codigo}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable String codigo) {
    if (!repository.existsById(codigo)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Servicio no encontrado");
    repository.deleteById(codigo);
  }
}
