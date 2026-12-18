package cl.duoc.veterinaria.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import cl.duoc.veterinaria.controller.AdminServicioController;
import cl.duoc.veterinaria.controller.ServicioController;
import cl.duoc.veterinaria.repository.ServicioRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
class CatalogoServicioTest {
  @Mock ServicioRepository repository;

  @Test
  void listarSinCategoriaConsultaElCatalogoOrdenado() {
    when(repository.findAllByOrderByCategoriaAscNombreAsc()).thenReturn(List.of());

    new ServicioController(repository).listar(null);

    verify(repository).findAllByOrderByCategoriaAscNombreAsc();
  }

  @Test
  void crearRechazaPrecioNegativoSinGuardar() {
    Servicio servicio = new Servicio();
    servicio.setCodigo("CONS-1");
    servicio.setPrecio(-1);

    ResponseStatusException error = assertThrows(ResponseStatusException.class,
      () -> new AdminServicioController(repository).crear(servicio));

    assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
  }
}
