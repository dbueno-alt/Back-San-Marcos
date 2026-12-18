package cl.duoc.veterinaria.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "productos")
public class Producto {
  @Id @Column(length = 12) private String codigo;
  @Column(nullable = false, length = 60) private String categoria;
  @Column(nullable = false, length = 140) private String nombre;
  @Column(length = 100) private String principioActivo;
  @Column(length = 100) private String presentacion;
  @Column(nullable = false, length = 60) private String especie;
  @Column(nullable = false) private Integer stock;
  @Column(name = "stock_critico", nullable = false) private Integer stockCritico;
  @Column(nullable = false) private Integer precio;
  @Column(length = 500) private String descripcion;
  @Column(length = 255) private String imagen;
  protected Producto() {}
  public String getCodigo() { return codigo; }
  public void setCodigo(String codigo) { this.codigo = codigo; }
  public String getCategoria() { return categoria; }
  public void setCategoria(String categoria) { this.categoria = categoria; }
  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }
  public String getPrincipioActivo() { return principioActivo; }
  public void setPrincipioActivo(String principioActivo) { this.principioActivo = principioActivo; }
  public String getPresentacion() { return presentacion; }
  public void setPresentacion(String presentacion) { this.presentacion = presentacion; }
  public String getEspecie() { return especie; }
  public void setEspecie(String especie) { this.especie = especie; }
  public Integer getStock() { return stock; }
  public void setStock(Integer stock) { this.stock = stock; }
  public Integer getStockCritico() { return stockCritico; }
  public void setStockCritico(Integer stockCritico) { this.stockCritico = stockCritico; }
  public Integer getPrecio() { return precio; }
  public void setPrecio(Integer precio) { this.precio = precio; }
  public String getDescripcion() { return descripcion; }
  public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
  public String getImagen() { return imagen; }
  public void setImagen(String imagen) { this.imagen = imagen; }
}
