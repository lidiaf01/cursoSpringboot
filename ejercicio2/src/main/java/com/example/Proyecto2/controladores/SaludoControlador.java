
package com.example.Proyecto2.controladores;

import com.example.Proyecto2.dto.Greeting;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.concurrent.atomic.AtomicLong;

@RestController
public class SaludoControlador {
    private static final String template = "Hola, %s!";
    private final AtomicLong counter = new AtomicLong();

    @GetMapping("/saludo")
    public Greeting saludo(@RequestParam(value = "nombre", defaultValue = "Lidia Artero") String nombre) {
        return new Greeting(counter.incrementAndGet(), String.format(template, nombre));
    }
}
