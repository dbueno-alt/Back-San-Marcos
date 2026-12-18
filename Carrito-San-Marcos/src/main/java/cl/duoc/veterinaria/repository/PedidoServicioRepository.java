package cl.duoc.veterinaria.repository;

import cl.duoc.veterinaria.model.PedidoServicio;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoServicioRepository extends JpaRepository<PedidoServicio, Long> {
  List<PedidoServicio> findAllByCorreoUsuarioOrderByCreadoEnDesc(String correoUsuario);
}
