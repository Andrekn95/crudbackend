package models.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.text.DecimalFormat;

import org.hibernate.type.descriptor.jdbc.VarcharJdbcType;

import jakarta.persistence.Column;

@Entity
public class Facturas {
  @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer usuario;
    
    @Column(nullable = false)
    private VarcharJdbcType observacion;
    
    @Column(nullable = false)
    private VarcharJdbcType numerofactura;

    @Column(nullable = false)
    private DecimalFormat montoTotal;

    @Column(nullable = false)
    private VarcharJdbcType estadoFactura;
    
    @Column(nullable = false)
    private VarcharJdbcType metodoPago;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsuario(Integer usuario) {
        this.usuario = usuario;
    }

    public void setObservacion(VarcharJdbcType observacion) {
        this.observacion = observacion;
    }

    public void setNumerofactura(VarcharJdbcType numerofactura) {
        this.numerofactura = numerofactura;
    }

    public void setMontoTotal(DecimalFormat montoTotal) {
        this.montoTotal = montoTotal;
    }

    public void setEstadoFactura(VarcharJdbcType estadoFactura) {
        this.estadoFactura = estadoFactura;
    }

    public void setMetodoPago(VarcharJdbcType metodoPago) {
        this.metodoPago = metodoPago;
    }

    public Integer getUsuario() {
        return usuario;
    }

    public VarcharJdbcType getObservacion() {
        return observacion;
    }

    public VarcharJdbcType getNumerofactura() {
        return numerofactura;
    }

    public DecimalFormat getMontoTotal() {
        return montoTotal;
    }

    public VarcharJdbcType getEstadoFactura() {
        return estadoFactura;
    }

    public VarcharJdbcType getMetodoPago() {
        return metodoPago;
    }


}
