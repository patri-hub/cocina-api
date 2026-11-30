package com.patricia.cocina_api;

import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
public class CocinaController {

    private final CocinaService cocinaService;

    public CocinaController(CocinaService cocinaService) {
        this.cocinaService = cocinaService;
    }

// --- Platos ---

@GetMapping("/platos")
public List<Plato> listarPlatos (
    @RequestParam (required = false) Boolean sinGluten,
    @RequestParam (required = false) Boolean vegetariano,
    @RequestParam (required = false) Boolean sinLactosa
) {
    return cocinaService.buscarPlatos(sinGluten, vegetariano, sinLactosa);
}

@GetMapping("/platos/{numero}")
public ResponseEntity<Plato> pedirPlato(@PathVariable String numero){
    return cocinaService.buscarPlatoPorNumero(numero)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}

// --- Bebidas ---

@GetMapping("/bebidas")
public List<Bebida> listarBebidas(
    @RequestParam (required = false) Boolean sinGluten,
    @RequestParam (required = false) Boolean sinLactosa
) {
    return cocinaService.buscarBebidas(sinGluten, sinLactosa);
}

@GetMapping("/bebidas/{numero}")
public ResponseEntity<Bebida> pedirBebida(@PathVariable String numero){
    return cocinaService.buscarBebidaPorNumero(numero)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}
 
// --- Saludo ---

@GetMapping("/saludo")
public Map<String, String> darSaludo() {
    return Map.of(
        "mensaje",
        "Bienvenido a mi cocina en Java"
        );
}
  }



