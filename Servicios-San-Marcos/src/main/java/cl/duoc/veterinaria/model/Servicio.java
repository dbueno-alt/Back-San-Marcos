package cl.duoc.veterinaria.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "servicios")
public class Servicio {
  @Id @Column(length = 12) private String codigo;
  @Column(nullable = false, length = 60) private String categoria;
  @Column(nullable = false, length = 140) private String nombre;
  @Column(nullable = false, length = 60) private String especie;
  @Column(nullable = false, length = 30) private String duracion;
  @Column(nullable = false) private Integer precio;
  @Column(length = 500) private String observaciones;
  @Column(length = 500) private String descripcion;
  @Column(length = 255) private String imagen;
  protected Servicio() {}
  public String getCodigo() { return codigo; }
  public void setCodigo(String codigo) { this.codigo = codigo; }
  public String getCategoria() { return categoria; }
  public void setCategoria(String categoria) { this.categoria = categoria; }
  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }
  public String getEspecie() { return especie; }
  public void setEspecie(String especie) { this.especie = especie; }
  public String getDuracion() { return duracion; }
  public void setDuracion(String duracion) { this.duracion = duracion; }
  public Integer getPrecio() { return precio; }
  public void setPrecio(Integer precio) { this.precio = precio; }
  public String getObservaciones() { return observaciones; }
  public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
  public String getDescripcion() { return descripcion; }
  public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
  public String getImagen() { return imagen; }
  public void setImagen(String imagen) { this.imagen = imagen; }
}
