package com.turrotel.reservas.controllers;

import com.turrotel.reservas.models.Habitacion;
import com.turrotel.reservas.services.HabitacionService;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller                              //Indico que esta clase se maneja a nivel web
@RequestMapping("/habitaciones")      //Indico que todas las URLs de este controlador empezarán por /habitaciones
public class HabitacionController {

    private final HabitacionService habitacionService;

    //Hago la inyeccion de dependencia por constructor del servicio habitacionService para poder utilizarla
    @Autowired
    public HabitacionController(HabitacionService habitacionService){
        this.habitacionService = habitacionService;
    }

    /* Este metodo responde a una solicitud GET desde la URL www.turrotel.com/habitaciones
       Se encarga de listar todas las habitaciones disponibles. */
    @GetMapping
    public String listarHabitaciones(Model model){

        //Pido la lista de habitaciones al servicio que a su vez se lo pedirá al repositorio y este a la BBDD
        List<Habitacion> lista = habitacionService.obtenerTodas();

        //Uso el objeto "model" para pasarle los datos a la vista HTML, el parametro es el nombre que uso en HTML
        model.addAttribute("habitaciones", lista);

        //Devuelvo el nombre del archivo HTML
        return "lista-habitaciones";
    }
}
