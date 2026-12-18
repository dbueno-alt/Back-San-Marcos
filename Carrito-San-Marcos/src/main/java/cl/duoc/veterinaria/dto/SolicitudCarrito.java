package cl.duoc.veterinaria.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.util.List;

public record SolicitudCarrito(@NotEmpty List<@Valid Item> items) {
  public record Item(@NotBlank String tipo, @NotBlank String codigo, @Min(1) @Max(20) int cantidad) {}
}
