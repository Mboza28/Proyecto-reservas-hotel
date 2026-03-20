package com.turrotel.reservas.models;

public enum Regimen {
    //Código_Interno (porcentaje, "Texto con espacios")
    TODO_INCLUIDO(0.30f, "Todo Incluido"),
    MEDIA_PENSION(0.15f, "Media Pensión"),
    SOLO_DESAYUNO(0.05f, "Solo Desayuno");

    private final float porcentaje;
    private final String nombreVisible;

    //Constructor del enum
    Regimen(float porcentaje, String nombreVisible) {
        this.porcentaje = porcentaje;
        this.nombreVisible = nombreVisible;
    }

    // Getters para poder usarlos en el resto del proyecto
    public float getPorcentaje() {
        return porcentaje;
    }

    public String getNombreVisible() {
        return nombreVisible;
    }
}