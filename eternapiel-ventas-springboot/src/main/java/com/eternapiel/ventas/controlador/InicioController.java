package com.eternapiel.ventas.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Redirige la ruta raiz ("/") directamente al listado de ventas,
 * para que al levantar la aplicacion no se muestre una pagina en blanco.
 */
@Controller
public class InicioController {

    @GetMapping("/")
    public String inicio() {
        return "redirect:/ventas";
    }
}
