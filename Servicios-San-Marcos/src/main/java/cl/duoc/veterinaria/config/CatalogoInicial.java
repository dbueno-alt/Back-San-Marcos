package cl.duoc.veterinaria.config;

import cl.duoc.veterinaria.model.Servicio;
import cl.duoc.veterinaria.repository.ServicioRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

@Component
public class CatalogoInicial implements CommandLineRunner {
  private final ServicioRepository repository;
  private final ObjectMapper mapper;
  public CatalogoInicial(ServicioRepository repository, ObjectMapper mapper) { this.repository = repository; this.mapper = mapper; }
  @Override public void run(String... args) throws Exception {
    if (repository.count() > 0) return;
    try (InputStream input = new ClassPathResource("catalogo-inicial.json").getInputStream()) {
      List<Servicio> servicios = mapper.readValue(input, new TypeReference<>() {});
      servicios.forEach(s -> {
        s.setDescripcion(s.getObservaciones() == null || s.getObservaciones().isBlank()
          ? "Atención veterinaria profesional para " + s.getEspecie().toLowerCase() + "." : s.getObservaciones());
        s.setImagen("/img/servicios/individuales/" + s.getCodigo() + ".jpg");
      });
      repository.saveAll(servicios);
    }
  }
}
