package com.turrotel.reservas.models;

public enum VarianteHabitacion {

    TERRAZA_MAR("Terraza con vista al mar"),
    TERRAZA_SIN_MAR("Terraza sin vista al mar"),
    SIN_TERRAZA("Sin terraza"),
    TERRAZA_SUITE("Terraza con piscina privada y vista al mar");

    private final String nombreVisible;

    VarianteHabitacion(String nombreVisible){
        this.nombreVisible = nombreVisible;
    }

    public String getNombreVisible(){
        return nombreVisible;
    }
}
