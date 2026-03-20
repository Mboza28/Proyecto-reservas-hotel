package com.turrotel.reservas.controllers;

import com.turrotel.reservas.models.Habitacion;
import com.turrotel.reservas.models.TipoHabitacion;
import com.turrotel.reservas.services.HabitacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/buscar")
public class BusquedaController {

    private final HabitacionService habitacionService;

    @Autowired
    public BusquedaController(HabitacionService habitacionService){
        this.habitacionService = habitacionService;
    }

    @GetMapping
    public String buscarDisponibilidad(@RequestParam("fechaEntrada") LocalDate fechaEntrada,
                                       @RequestParam("fechaSalida") LocalDate fechaSalida,
                                       Model model){

        if(fechaSalida.isBefore(fechaEntrada) || fechaSalida.isEqual(fechaEntrada)){
            model.addAttribute("error", "La fecha de salida debe ser posterior a la fecha de entrada.");
            return "index";
        }

        List<Habitacion> disponibles = habitacionService.obtenerDisponibles(fechaEntrada, fechaSalida);

        System.out.println(">>> FECHAS: " + fechaEntrada + " a " + fechaSalida);
        System.out.println(">>> HABITACIONES LIBRES EN BBDD: " + disponibles.size());

        Map<TipoHabitacion, List<Habitacion>> habitacionesAgrupadas = disponibles.stream().collect(Collectors.groupingBy(Habitacion::getTipoHabitacion));

        System.out.println(">>> GRUPOS CREADOS: " + habitacionesAgrupadas.size());

        model.addAttribute("habitacionesAgrupadas", habitacionesAgrupadas);

        model.addAttribute("fechaEntradaBuscada", fechaEntrada);
        model.addAttribute("fechaSalidaBuscada", fechaSalida);

        return "index";
    }
}
