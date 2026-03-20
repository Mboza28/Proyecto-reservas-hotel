package com.turrotel.reservas.services;

import com.turrotel.reservas.models.*;
import com.turrotel.reservas.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

//Indico que esta clase es un componente con la lógica de negocio
@Service
public class ReservaService {

    //Declaro los tres repositorios como atributos para poder usarlos
    private final ReservaRepository reservaRepository;
    private final HabitacionRepository habitacionRepository;
    private final ClienteRepository clienteRepository;

    //Uso el constructor para inyectar la dependencia del repositorio. Pasandole el atributo creado anteriormente
    //Con Autowired le digo que hay en el proyecto un repositorio que encaja aqui, lo buscará automaticamente
    @Autowired
    public ReservaService(ReservaRepository reservaRepository, HabitacionRepository habitacionRepository, ClienteRepository clienteRepository){
        this.reservaRepository = reservaRepository;
        this.habitacionRepository = habitacionRepository;
        this.clienteRepository = clienteRepository;
    }

    //Metodo para obtener todas las reservas (utilizando el metodo del repositorio de consulta a la BBDD)
    public List<Reserva> obtenerTodas(){
        return reservaRepository.findAll();
    }


    //Metodo para obtener una reserva (utilizando el metodo del respositorio)
    public Reserva obtenerReserva(Long id){
        return reservaRepository.findById(id).orElse(null);
    }


    //Metodo de creación de una nueva reserva, aqui implemento algunas de las reglas de negocio
    public Reserva guardarReserva(Reserva nuevaReserva, Long idCliente, Long idHabitacion){

        Cliente cliente = clienteRepository.findById(idCliente).orElse(null);
        Habitacion habitacion = habitacionRepository.findById(idHabitacion).orElse(null);

        //Verificación de que el usuario o la habitación no existan
        if(cliente == null || habitacion == null){
            throw new RuntimeException("Error: Cliente o Habitación no encontrados");
        }

        //Regla de negocio 0: no reservar en el pasado
        if(nuevaReserva.getFechaEntrada().isBefore(LocalDate.now())){
            throw new RuntimeException("Error: La fecha de entrada no puede ser anterior al día de hoy.");
        }

        //Regla de negocio 1: minimo de 2 noches
        //Utilizo ChronoUnit que calcula automaticamente la diferencia entre fechas teniendo en cuenta cambios de año, años bisiestos..
        long noches = ChronoUnit.DAYS.between(nuevaReserva.getFechaEntrada(), nuevaReserva.getFechaSalida());
        if(noches < 2){
            throw new RuntimeException("No se puede reservar menos de dos noches.");
        }

        //Regla de negocio 2: fechas no solapadas con otras reservas en esa habitacion
        //Crearé una consulta SQL personalizada para verificarlo en el repositorio puesto que es compleja la logica
        //Le paso los argumentos que necesita la consulta creada de forma manual en el repositorio
        boolean estaOcupada = reservaRepository.existeSolapamiento(
                habitacion.getId(),
                nuevaReserva.getFechaEntrada(),
                nuevaReserva.getFechaSalida()
        );

        if(estaOcupada){
            throw new RuntimeException("Lo sentimos, la habitación seleccionada ya está reservada en esas fechas");
        }

        //Para calcular el precio sin IVA y el Total necesito el porcentaje asociado al régimen elegido por el usuario
        float porcentajeAplicadoRegimen = nuevaReserva.getRegimen().getPorcentaje();
        nuevaReserva.setPorcentajeRegimen(porcentajeAplicadoRegimen);

        //Calculo el precio de una noche completa
        BigDecimal precioBase = habitacion.getPrecioBase();
        BigDecimal porcentaje  = BigDecimal.valueOf(porcentajeAplicadoRegimen);
        BigDecimal precioRegimen = precioBase.multiply(porcentaje);
        BigDecimal precioNocheCompleta = precioBase.add(precioRegimen);

        BigDecimal totalNoches = BigDecimal.valueOf(noches);

        //Multiplico por los días de estancia (Ya calculados arriba al verificar numero de noches)
        BigDecimal precioTotalSinIva = precioNocheCompleta.multiply(totalNoches);

        //Le sumo el 21% de IVA
        BigDecimal iva = BigDecimal.valueOf(1.21);
        BigDecimal precioFinal = precioTotalSinIva.multiply(iva);

        precioFinal = precioFinal.setScale(2, java.math.RoundingMode.HALF_UP);

        //Lo seteo a la reserva antes de guardarla
        nuevaReserva.setPrecioTotal(precioFinal);
        nuevaReserva.setCliente(cliente);
        nuevaReserva.setHabitacion(habitacion);

        return reservaRepository.save(nuevaReserva);
    }

    public void borrarReserva(Long id){

        Reserva reserva = reservaRepository.findById(id).orElse(null);

        //Excepcion para evitar NullPointerException y verificar que existe la reserva.
        if(reserva == null){
            throw new RuntimeException("Error: La reserva que intenta cancelar no existe.");
        }

        //Regla de negocio 3: Cancelación con un máximo de 10 dias previos
        //Utilizo ChronoUnit para ver cuantos dias hay entre la fecha actual de consulta y la fecha de entrada
        long diasRestantes = ChronoUnit.DAYS.between(LocalDate.now(), reserva.getFechaEntrada());

        if(diasRestantes < 10){
            throw new RuntimeException("Quedan menos de 10 días para su estancia. Según nuestra Politica de Cancelación no puede cancelar su reserva.");
        }

        reservaRepository.deleteById(id);
    }
}
