package com.andres.backend.app.factura.services;

import models.entities.Usuarios;
import java.util.List;
import java.util.Optional;

public interface UserService {
    List<Usuarios> findAll();
    Optional<Usuarios> findById(Long id);
    Usuarios save(Usuarios usuario);
    void deleteById(Long id);
}
