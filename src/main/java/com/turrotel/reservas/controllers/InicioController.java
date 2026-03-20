package com.turrotel.reservas.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.turrotel.reservas.models.TipoHabitacion;

@Controller                              //Indico que esta clase se maneja a nivel web
@RequestMapping("/")                  //Indico que todas las URLs de este controlador empezarán por /
public class InicioController {

    @GetMapping
    public String inicio(Model model) {
        // Pasamos todos los valores del ENUM (Doble, Triple, Suite, Suite Superior)
        // El metodo .values() devuelve un array con las constantes del Enum
        model.addAttribute("tiposHabitacion", TipoHabitacion.values());

        return "index";
    }
}