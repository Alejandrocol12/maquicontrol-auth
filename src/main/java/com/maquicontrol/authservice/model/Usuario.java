package com.maquicontrol.authservice.model;
import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")

public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // nombre de usuario
    @Column(name = "nombre", nullable = false)
    private String nombre;

    // correo
    @Column(name = "correo", nullable = false, unique = true)
    private String correo;

    // contraseña
    @Column(name = "contrasena", nullable = false)
    private String contrasena;

    // rol del usuario
    @Column(name = "rol", nullable = false)
    private String rol;

    // hibernate
    public Usuario() {}

    // constructor con parámetros
    public Usuario(String nombre, String correo, String contrasena, String rol) {
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.rol = rol;
    }
    // getters y setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public String getContrasena() {
        return contrasena;
    }
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
    public String getRol() {
        return rol;
    }
    public void setRol(String rol) {
        this.rol = rol;
    }
    
    
}
