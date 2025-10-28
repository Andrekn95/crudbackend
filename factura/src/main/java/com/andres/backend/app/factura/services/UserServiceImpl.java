package com.andres.backend.app.factura.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import models.entities.Usuarios;
import com.andres.backend.app.factura.repositories.UsuariosRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl {

    private final UsuariosRepository usuariosRepository;

    public UserServiceImpl(UsuariosRepository usuariosRepository) {
        this.usuariosRepository = usuariosRepository;
    }

    @Transactional(readOnly = true)
    public List<Usuarios> findAll() {
        return usuariosRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Usuarios> findById(Long id) {
        return usuariosRepository.findById(id);
    }

    @Transactional
    public Usuarios save(Usuarios usuario) {
        return usuariosRepository.save(usuario);
    }

    @Transactional
    public void deleteById(Long id) {
        usuariosRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Usuarios> findByCorreo(String correo) {
        return usuariosRepository.findByCorreo(correo);
    }

    @Transactional
    public Optional<Usuarios> update(Usuarios usuario, Long id) {
        Optional<Usuarios> usuarioOptional = findById(id);
        if (usuarioOptional.isPresent()) {
            Usuarios existingUsuario = usuarioOptional.get();
            existingUsuario.setNombre(usuario.getNombre());
            existingUsuario.setCedula(usuario.getCedula());
            existingUsuario.setTelefono(usuario.getTelefono());
            existingUsuario.setCorreo(usuario.getCorreo());
            existingUsuario.setActivo(usuario.getActivo());
            existingUsuario.setRol(usuario.getRol());
            existingUsuario.setNegocio(usuario.getNegocio());
            return Optional.of(usuariosRepository.save(existingUsuario));
        }
        return Optional.empty();
    }
}
