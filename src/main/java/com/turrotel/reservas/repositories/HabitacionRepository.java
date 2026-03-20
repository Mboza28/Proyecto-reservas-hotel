package com.turrotel.reservas.repositories;

import com.turrotel.reservas.models.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface HabitacionRepository extends JpaRepository<Habitacion, Long>{

    @Query("SELECT h FROM Habitacion h WHERE h.id NOT IN " +
            "(SELECT r.habitacion.id FROM Reserva r WHERE r.fechaEntrada < :fechaSalida AND r.fechaSalida > :fechaEntrada)")
    List<Habitacion> encontrarDisponibles(@Param("fechaEntrada") LocalDate fechaEntrada,
                                          @Param("fechaSalida") LocalDate fechaSalida);
}


/* Le pone la etiqueta @Repository a la interfaz indicando que es un repositorio.
   Es decir esta interfaz será la encargada del acceso a la tabla Habitacion de la BBDD.

   Hereda toda la clase JpaRepository con sus metodos como save(), findAll(), findById()....

   Para esto tenemos que pasarle la clase que queremos gestionar de los models son @Entity
   y tablas de la BBDD y hacerlo a traves de su clave primaria ID que es de tipo Long */

