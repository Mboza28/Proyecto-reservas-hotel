package com.turrotel.reservas.models;

public enum Rol {
    CLIENTE("Usuario final"),
    ADMIN("Administrador del sistema");

    private final String descripcion;

    Rol(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
