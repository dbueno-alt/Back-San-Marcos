package cl.duoc.veterinaria.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public record CitaClienteRequest(
  @NotBlank
  @Size(max = 100, message = "El nombre de la mascota no puede superar 100 caracteres")
  String nombreMascota,

  @NotBlank
  @Size(max = 50, message = "La especie no puede superar 50 caracteres")
  String especie,

  @NotNull
  @Future(message = "La fecha y hora deben ser futuras")
  LocalDateTime fechaHora,

  @NotBlank
  @Size(max = 500, message = "El motivo no puede superar 500 caracteres")
  String motivo,

  boolean recordatorioSolicitado
) {}
