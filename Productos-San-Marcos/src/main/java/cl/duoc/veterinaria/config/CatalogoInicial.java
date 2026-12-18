package cl.duoc.veterinaria.config;

import cl.duoc.veterinaria.model.Producto;
import cl.duoc.veterinaria.repository.ProductoRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

@Component
public class CatalogoInicial implements CommandLineRunner {
  private final ProductoRepository repository; private final ObjectMapper mapper;
  public CatalogoInicial(ProductoRepository repository, ObjectMapper mapper) { this.repository = repository; this.mapper = mapper; }
  @Override public void run(String... args) throws Exception {
    if (repository.count() > 0) return;
    try (InputStream input = new ClassPathResource("productos-iniciales.json").getInputStream()) {
      repository.saveAll(mapper.readValue(input, new TypeReference<List<Producto>>() {}));
    }
  }
}
