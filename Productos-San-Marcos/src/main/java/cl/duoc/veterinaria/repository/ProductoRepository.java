package cl.duoc.veterinaria.repository;

import cl.duoc.veterinaria.model.Producto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, String> {
  List<Producto> findAllByOrderByCategoriaAscNombreAsc();
  List<Producto> findByCategoriaIgnoreCaseOrderByNombreAsc(String categoria);
}
