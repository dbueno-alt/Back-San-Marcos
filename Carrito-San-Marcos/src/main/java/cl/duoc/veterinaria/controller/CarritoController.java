package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.dto.SolicitudCarrito;
import cl.duoc.veterinaria.model.PedidoServicio;
import cl.duoc.veterinaria.repository.PedidoServicioRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/carrito")
public class CarritoController {
  private final PedidoServicioRepository repository;
  private final ObjectMapper mapper;
  public CarritoController(PedidoServicioRepository repository, ObjectMapper mapper) { this.repository = repository; this.mapper = mapper; }

  @PostMapping("/pedidos") @ResponseStatus(HttpStatus.CREATED)
  public Map<String, Object> solicitar(@Valid @RequestBody SolicitudCarrito request, Principal usuario) throws Exception {
    PedidoServicio pedido = new PedidoServicio();
    pedido.setCorreoUsuario(usuario.getName());
    pedido.setItemsJson(mapper.writeValueAsString(request.items()));
    pedido = repository.save(pedido);
    return Map.of("id", pedido.getId(), "codigo", "SOL-" + pedido.getId(), "estado", pedido.getEstado(), "creadoEn", pedido.getCreadoEn());
  }

  @GetMapping("/pedidos")
  public List<Map<String, Object>> misSolicitudes(Principal usuario) throws Exception {
    return repository.findAllByCorreoUsuarioOrderByCreadoEnDesc(usuario.getName()).stream().map(p -> {
      try { return Map.<String, Object>of("id", p.getId(), "codigo", "SOL-" + p.getId(), "estado", p.getEstado(), "creadoEn", p.getCreadoEn(), "items", mapper.readTree(p.getItemsJson())); }
      catch (Exception e) { throw new IllegalStateException("No se pudo leer el detalle de la solicitud", e); }
    }).toList();
  }
}
