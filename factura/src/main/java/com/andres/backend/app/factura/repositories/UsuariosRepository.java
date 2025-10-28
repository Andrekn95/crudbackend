package com.andres.backend.app.factura.repositories;

import org.springframework.data.repository.CrudRepository;
import models.entities.Usuarios;
import java.util.List;
import java.util.Optional;

public interface UsuariosRepository extends CrudRepository<Usuarios, Long> {
	List<Usuarios> findAll();
	Optional<Usuarios> findById(Long id);
	Optional<Usuarios> findByCorreo(String correo);
}
