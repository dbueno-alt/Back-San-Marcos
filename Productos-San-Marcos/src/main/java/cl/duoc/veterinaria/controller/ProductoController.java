package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.model.Producto;
import cl.duoc.veterinaria.repository.ProductoRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {
  private final ProductoRepository repository;
  public ProductoController(ProductoRepository repository) { this.repository = repository; }
  @GetMapping public List<Producto> listar(@RequestParam(required = false) String categoria) {
    return categoria == null || categoria.isBlank() ? repository.findAllByOrderByCategoriaAscNombreAsc()
      : repository.findByCategoriaIgnoreCaseOrderByNombreAsc(categoria.trim());
  }
  @GetMapping("/{codigo}") public Producto buscar(@PathVariable String codigo) {
    return repository.findById(codigo).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
  }
}
