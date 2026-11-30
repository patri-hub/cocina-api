package com.patricia.cocina_api;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service 
public class CocinaService{

    private final Map<String,Plato> menuDelDia = Map.of(
        "1", new Plato("1", "Tortilla de patatas", 8.50, true, false, false),
        "2", new Plato("2", "Lentejas estofadas", 9.00, false, true, false),
        "3", new Plato("3", "Tarta de queso", 5.50, true, true, true)
    );
    
    private final Map<String, Bebida> bebidaFresquita = Map.of(
        "1", new Bebida("1", "Cocacola", 2.50, false, false),
        "2", new Bebida("2", "Cerveza Cruzcampo", 1.80, false, true),
        "3", new Bebida("3", "Batido de chocolate", 2.00, true, false)
    );

    public List<Plato> buscarPlatos(Boolean sinGluten, Boolean vegetariano, Boolean sinLactosa){
        return menuDelDia.values().stream()
               .filter(plato -> sinGluten == null || !plato.gluten() == sinGluten)
               .filter(plato -> vegetariano == null || plato.vegetariano() == vegetariano)
               .filter(plato -> sinLactosa == null || !plato.lactosa() == sinLactosa)
               .toList();
    }

    public Optional<Plato> buscarPlatoPorNumero(String numero) {
        return Optional.ofNullable(menuDelDia.get(numero));
    }

    public List<Bebida> buscarBebidas(Boolean sinGluten, Boolean sinLactosa){
        return bebidaFresquita.values().stream()
               .filter(bebida -> sinGluten == null || !bebida.gluten() == sinGluten)
               .filter(bebida -> sinLactosa == null || !bebida.lactosa() == sinLactosa)
               .toList();
    }

    public Optional<Bebida> buscarBebidaPorNumero(String numero){
        return Optional.ofNullable(bebidaFresquita.get(numero));
    }
}

