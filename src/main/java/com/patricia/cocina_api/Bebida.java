package com.patricia.cocina_api;

public record Bebida(
    String numero,
    String nombre,
    double precio,
    boolean lactosa,
    boolean gluten
) {}
