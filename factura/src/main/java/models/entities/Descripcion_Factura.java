package models.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

@Entity
@Table(name = "descripcion_factura")    
public class Descripcion_Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String cantidad;

    @Column(nullable = false)
    private String precio_unitario;

    @Column(nullable = false)
    private String subtotal_linea;

    @Column(nullable = false)
    private String impuesto_linea;

    @Column(nullable = false)
    private String producto_id;

    public Long getId() {
        return id;
    }

    public String getCantidad() {
        return cantidad;
    }

    public String getPrecio_unitario() {
        return precio_unitario;
    }

    public String getSubtotal_linea() {
        return subtotal_linea;
    }

    public String getImpuesto_linea() {
        return impuesto_linea;
    }

    public String getProducto_id() {
        return producto_id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecio_unitario(String precio_unitario) {
        this.precio_unitario = precio_unitario;
    }

    public void setSubtotal_linea(String subtotal_linea) {
        this.subtotal_linea = subtotal_linea;
    }

    public void setImpuesto_linea(String impuesto_linea) {
        this.impuesto_linea = impuesto_linea;
    }

    public void setProducto_id(String producto_id) {
        this.producto_id = producto_id;
    }
}
