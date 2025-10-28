package models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Usuario_rol")
public class Usuario_rol {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "id_usuario", nullable = false)
    private Integer idUsuario;
@Column(name = "id_rol", nullable = false)
    private Integer idRol;
@Column(name = "Usuario", nullable = false)
    private Integer usuario;
public Integer getIdUsuario() {
    return idUsuario;
}
public Integer getIdRol() {
    return idRol;
}
public Integer getUsuario() {
    return usuario;
}
public void setIdUsuario(Integer idUsuario) {
    this.idUsuario = idUsuario;
}
public void setIdRol(Integer idRol) {
    this.idRol = idRol;
}
public void setUsuario(Integer usuario) {
    this.usuario = usuario;
}
}
