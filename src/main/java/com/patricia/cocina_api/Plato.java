package com.patricia.cocina_api;

public record Plato(
    String numero,
    String nombre,
    double precio, 
    boolean vegetariano,
    boolean gluten,
    boolean lactosa
) {}
    


