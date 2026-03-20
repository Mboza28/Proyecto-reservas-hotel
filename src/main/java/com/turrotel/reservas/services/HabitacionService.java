package com.turrotel.reservas.services;

import com.turrotel.reservas.models.Habitacion;
import com.turrotel.reservas.repositories.HabitacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;


//Indico que esta clase es un componente con la lógica de negocio
@Service
public class HabitacionService {

    //Declaro el repositorio correspondiente como si fuera un atributo para poder usarlo
    private final HabitacionRepository habitacionRepository;

    //Uso el constructor para inyectar la dependencia del repositorio. Pasandole el atributo creado anteriormente
    //Con Autowired le digo que hay en el proyecto un repositorio que encaja aqui, lo buscará automaticamente
    @Autowired
    public HabitacionService(HabitacionRepository habitacionRepository){
        this.habitacionRepository = habitacionRepository;
    }

    //Metodo para obtener todas las habitaciones (utilizando el metodo del repositorio de consulta a la BBDD)
    public List<Habitacion> obtenerTodas(){
        return habitacionRepository.findAll();
    }

    //Metodo para guardar una habitacion en la tabla habitaciones (utilizando el metodo del respositorio)
    public Habitacion guardarHabitacion(Habitacion habitacion){
        return habitacionRepository.save(habitacion);
    }

    public List<Habitacion> obtenerDisponibles(LocalDate fechaEntrada, LocalDate fechaSalida){
        return habitacionRepository.encontrarDisponibles(fechaEntrada, fechaSalida);
    }
}
