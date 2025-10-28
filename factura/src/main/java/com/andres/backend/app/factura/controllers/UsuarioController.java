package com.andres.backend.app.factura.controllers;

import models.entities.Usuarios;
import com.andres.backend.app.factura.services.UserServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UserServiceImpl usuarioService;

    public UsuarioController(UserServiceImpl usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<Usuarios>> getAll() {
        List<Usuarios> list = usuarioService.findAll();
        return ResponseEntity.ok(list);
    }

    // GET by id
    @GetMapping("/{id}")
    public ResponseEntity<Usuarios> getById(@PathVariable Long id) {
        Optional<Usuarios> o = usuarioService.findById(id);
        return o.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST create
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Usuarios usuario) {

        if (usuarioService.findByCorreo(usuario.getCorreo()).isPresent()) {
            return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(String.format("Ya existe un usuario con el correo %s", usuario.getCorreo()));
        }

        try {
            Usuarios saved = usuarioService.save(usuario);
            URI location = new URI("/usuarios/" + saved.getId());
            return ResponseEntity.created(location).body(saved);
        } catch (Exception e) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Error al crear el usuario: " + e.getMessage());
        }
    }

    // PUT update
    @PutMapping("/{id}")
    public ResponseEntity<Usuarios> update(@RequestBody Usuarios usuario, @PathVariable Long id) {
        Optional<Usuarios> o = usuarioService.update(usuario, id);
        if (o.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(o.get());
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Optional<Usuarios> o = usuarioService.findById(id);
        if (o.isPresent()) {
            usuarioService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
