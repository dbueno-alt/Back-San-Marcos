package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.model.PedidoServicio;
import cl.duoc.veterinaria.repository.PedidoServicioRepository;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/pedidos")
public class AdminPedidoController {
  private final PedidoServicioRepository repository;
  public AdminPedidoController(PedidoServicioRepository repository) { this.repository = repository; }
  @GetMapping public List<PedidoServicio> listar() { return repository.findAll(); }
  @PatchMapping("/{id}/estado") public PedidoServicio actualizarEstado(@PathVariable Long id, @RequestBody EstadoRequest request) {
    PedidoServicio pedido = repository.findById(id).orElseThrow();
    if (!List.of("PENDIENTE", "CONFIRMADA", "RECHAZADA", "ATENDIDA").contains(request.estado())) throw new IllegalArgumentException("Estado no válido");
    pedido.setEstado(request.estado()); return repository.save(pedido);
  }
  public record EstadoRequest(String estado) {}
}
