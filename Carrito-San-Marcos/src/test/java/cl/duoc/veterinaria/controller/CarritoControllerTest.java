package cl.duoc.veterinaria.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import cl.duoc.veterinaria.dto.SolicitudCarrito;
import cl.duoc.veterinaria.model.PedidoServicio;
import cl.duoc.veterinaria.repository.PedidoServicioRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.security.Principal;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CarritoControllerTest {
  @Mock PedidoServicioRepository repository;

  @Test
  void crearPedidoAsociaElCorreoAutenticadoYGuardaLosItems() throws Exception {
    when(repository.save(any(PedidoServicio.class))).thenAnswer(invocacion -> {
      PedidoServicio pedido = invocacion.getArgument(0);
      Field id = PedidoServicio.class.getDeclaredField("id");
      id.setAccessible(true);
      id.set(pedido, 42L); // Simula el ID que asigna la base de datos.
      return pedido;
    });
    SolicitudCarrito solicitud = new SolicitudCarrito(List.of(
      new SolicitudCarrito.Item("producto", "MED-1", 2)));
    Principal usuario = () -> "cliente@ejemplo.cl";

    Map<String, Object> respuesta = new CarritoController(repository, new ObjectMapper())
      .solicitar(solicitud, usuario);

    ArgumentCaptor<PedidoServicio> captor = ArgumentCaptor.forClass(PedidoServicio.class);
    verify(repository).save(captor.capture());
    assertEquals("cliente@ejemplo.cl", captor.getValue().getCorreoUsuario());
    assertEquals(42L, respuesta.get("id"));
    assertEquals("SOL-42", respuesta.get("codigo"));
    assertEquals("[ {\"tipo\":\"producto\",\"codigo\":\"MED-1\",\"cantidad\":2} ]"
        .replace(" ", ""), captor.getValue().getItemsJson());
  }

  @Test
  void listarPedidosConsultaSoloLosDelUsuarioAutenticado() throws Exception {
    Principal usuario = () -> "cliente@ejemplo.cl";
    when(repository.findAllByCorreoUsuarioOrderByCreadoEnDesc(usuario.getName()))
      .thenReturn(List.of());

    List<Map<String, Object>> pedidos = new CarritoController(repository, new ObjectMapper())
      .misSolicitudes(usuario);

    assertEquals(0, pedidos.size());
    verify(repository).findAllByCorreoUsuarioOrderByCreadoEnDesc("cliente@ejemplo.cl");
  }
}
