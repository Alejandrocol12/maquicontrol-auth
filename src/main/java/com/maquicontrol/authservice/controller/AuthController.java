package com.maquicontrol.authservice.controller;

import com.maquicontrol.authservice.model.Usuario;
import com.maquicontrol.authservice.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/registro")
    public ResponseEntity<String> registro(@RequestBody Usuario usuario) {
        // Verificar si el email ya existe
        Optional<Usuario> existente = usuarioRepository.findByCorreo(usuario.getCorreo());
        if (existente.isPresent()) {
            return ResponseEntity.badRequest().body("El correo ya esta registrado.");
        }
        // Guardar el usuario en MySQL
        usuarioRepository.save(usuario);
        return ResponseEntity.ok("Usuario registrado correctamente.");
    }

 
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Usuario usuario) {
        // Buscar usuario por correo
        Optional<Usuario> encontrado = usuarioRepository.findByCorreo(usuario.getCorreo());
        if (encontrado.isEmpty()) {
            return ResponseEntity.badRequest().body("Error: usuario no encontrado.");
        }
        // Verificar contrasena
        if (!encontrado.get().getContrasena().equals(usuario.getContrasena())) {
            return ResponseEntity.badRequest().body("Error: contraseña incorrecta.");
        }
        return ResponseEntity.ok("Autenticacion satisfactoria. Bienvenido " + encontrado.get().getNombre());
    }
}