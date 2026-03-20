package com.turrotel.reservas.repositories;

import com.turrotel.reservas.models.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long>{

    //Consulta personalizada para detectar solapamientos en las fechas de entrada y salida
    //Logica que hay que traducir a consulta - (Entrada_Antigua < Salida_Nueva) Y (Salida_Antigua > Entrada_Nueva)
    //Devuelve TRUE si encuentra al menos una reserva que coincida con esas fechas y esa habitacion
    @Query("SELECT COUNT(r) > 0 FROM Reserva AS r WHERE r.habitacion.id = :habitacionId " +
            "AND r.fechaEntrada < :fechaSalida AND r.fechaSalida > :fechaEntrada")
    boolean existeSolapamiento(@Param("habitacionId") Long habitacionId,                //Con @Param puedo pasarle directamente
                               @Param("fechaEntrada") LocalDate fechaEntrada,           //las variables que quiera dentro de la
                               @Param("fechaSalida") LocalDate fechaSalida);            //consulta
}


/* Le pone la etiqueta @Repository a la interfaz indicando que es un repositorio.
   Es decir esta interfaz será la encargada del acceso a la tabla Habitacion de la BBDD.

   Hereda toda la clase JpaRepository con sus metodos como save(), findAll(), findById()....

   Y ademas implementa un metodo creado para que utilicen las clases que la implementen y lo necesiten creado de forma
   manual, en este caso para consultar si existen reservas en fechas que pida el usuario para cierta habitacion

   Para esto tenemos que pasarle la clase que queremos gestionar de los models son @Entity
   y tablas de la BBDD y hacerlo a traves de su clave primaria ID que es de tipo Long */


