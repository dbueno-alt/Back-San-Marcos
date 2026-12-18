package cl.duoc.veterinaria.repository;

import cl.duoc.veterinaria.model.Servicio;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicioRepository extends JpaRepository<Servicio, String> {
  List<Servicio> findAllByOrderByCategoriaAscNombreAsc();
  List<Servicio> findByCategoriaIgnoreCaseOrderByNombreAsc(String categoria);
}
