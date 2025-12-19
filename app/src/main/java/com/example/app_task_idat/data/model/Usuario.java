package com.example.app_task_idat.data.model;

public class Usuario {
    private String id;
    private String email;
    private String nombre;
    private String password;
    public Usuario() {
    }

    public Usuario(String id, String email, String nombre, String password) {
        this.id = id;
        this.email = email;
        this.nombre = nombre;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPassword() {
        return password;
    }

    // SETTERS
    public void setId(String id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
