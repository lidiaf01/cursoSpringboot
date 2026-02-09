// Autor: Lidia Artero
package com.iescastelar.proyecto1.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HolaControlador {

    @GetMapping ("/hola")
    public String hola(
            @RequestParam(name = "nombre", required = false, defaultValue = "Lidia Artero") String nombre,
            Model modelo
    )
    {
        modelo.addAttribute("nombre", nombre);
        return "hola";
    }
}