package models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "productos")
public class Productos {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
@Column(name = "id_producto", nullable = false)
    private Integer idProducto;

@Column(name = "nombre", nullable = false)
    private String nombre;
@Column(name = "Activo", nullable = false)
    private String activo;
@Column(name = "precio", nullable = false)
    private String precioVenta;
@Column(name = "Stock", nullable = false)
    private String stock;
public Long getId() {
    return id;
}
public Integer getIdProducto() {
    return idProducto;
}
public String getNombre() {
    return nombre;
}
public void setId(Long id) {
    this.id = id;
}
public void setIdProducto(Integer idProducto) {
    this.idProducto = idProducto;
}
public void setNombre(String nombre) {
    this.nombre = nombre;
}
public void setActivo(String activo) {
    this.activo = activo;
}
public void setPrecioVenta(String precioVenta) {
    this.precioVenta = precioVenta;
}
public void setStock(String stock) {
    this.stock = stock;
}
public String getActivo() {
    return activo;
}
public String getPrecioVenta() {
    return precioVenta;
}
public String getStock() {
    return stock;
}

}
