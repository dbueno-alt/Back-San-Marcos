package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.model.Producto;
import cl.duoc.veterinaria.repository.ProductoRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/admin/productos")
public class AdminProductoController {
  private final ProductoRepository repository;
  public AdminProductoController(ProductoRepository repository) { this.repository = repository; }
  @GetMapping public List<Producto> listar() { return repository.findAllByOrderByCategoriaAscNombreAsc(); }
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public Producto crear(@RequestBody Producto producto) {
    validar(producto);
    if (repository.existsById(producto.getCodigo())) throw new ResponseStatusException(HttpStatus.CONFLICT, "El código ya existe");
    return repository.save(producto);
  }
  @PutMapping("/{codigo}") public Producto actualizar(@PathVariable String codigo, @RequestBody Producto producto) {
    if (!repository.existsById(codigo)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado");
    producto.setCodigo(codigo); validar(producto); return repository.save(producto);
  }
  @DeleteMapping("/{codigo}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable String codigo) {
    if (!repository.existsById(codigo)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado");
    repository.deleteById(codigo);
  }
  private void validar(Producto p) {
    if (p.getCodigo() == null || p.getCodigo().isBlank() || p.getPrecio() == null || p.getPrecio() < 0 || p.getStock() == null || p.getStock() < 0)
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Código, stock y precio válido son obligatorios");
  }
}
