package cl.duoc.veterinaria.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "solicitudes_servicios")
public class PedidoServicio {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  @Column(name = "correo_usuario", nullable = false, length = 190) private String correoUsuario;
  @Lob @Column(name = "items_json", nullable = false) private String itemsJson;
  @Column(nullable = false, length = 30) private String estado = "PENDIENTE";
  @Column(name = "creado_en", nullable = false) private Instant creadoEn = Instant.now();
  public PedidoServicio() {}
  public Long getId() { return id; }
  public String getCorreoUsuario() { return correoUsuario; }
  public void setCorreoUsuario(String correoUsuario) { this.correoUsuario = correoUsuario; }
  public String getItemsJson() { return itemsJson; }
  public void setItemsJson(String itemsJson) { this.itemsJson = itemsJson; }
  public String getEstado() { return estado; }
  public void setEstado(String estado) { this.estado = estado; }
  public Instant getCreadoEn() { return creadoEn; }
}
