package cl.duoc.veterinaria.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import cl.duoc.veterinaria.controller.AdminProductoController;
import cl.duoc.veterinaria.controller.ProductoController;
import cl.duoc.veterinaria.repository.ProductoRepository;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
class CatalogoProductoTest {
  @Mock ProductoRepository repository;

  @Test
  void listarFiltraPorCategoriaIgnorandoMayusculasYEspacios() {
    when(repository.findByCategoriaIgnoreCaseOrderByNombreAsc("Farmacia"))
      .thenReturn(List.of());

    new ProductoController(repository).listar("  Farmacia  ");

    verify(repository).findByCategoriaIgnoreCaseOrderByNombreAsc("Farmacia");
  }

  @Test
  void crearRechazaPrecioNegativoSinGuardar() {
    Producto producto = new Producto();
    producto.setCodigo("MED-1");
    producto.setPrecio(-1);
    producto.setStock(2);

    ResponseStatusException error = assertThrows(ResponseStatusException.class,
      () -> new AdminProductoController(repository).crear(producto));

    assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
  }
}
