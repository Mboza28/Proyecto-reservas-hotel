package com.turrotel.reservas.models;

public enum TipoHabitacion {

    HABITACION_DOBLE("Habitación Doble"),
    HABITACION_TRIPLE("Habitación Triple"),
    SUITE("Suite"),
    SUITE_SUPERIOR("Suite Superior");

    private final String nombreVisible;

    TipoHabitacion(String nombreVisible){
        this.nombreVisible = nombreVisible;
    }

    public String getNombreVisible(){
        return nombreVisible;
    }
}
