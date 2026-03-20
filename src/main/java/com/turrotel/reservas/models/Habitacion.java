package com.turrotel.reservas.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity                                       //Indico que esta clase es una tabla en la BD
@Table(name = "habitaciones")                 //Indico el nombre que tiene la tabla en la BD
@Data                                         //Crea getters, setters y toString de cada atributo (Lombok)
@NoArgsConstructor                            //Crea un constructor vacio (Lombok) JPA lo EXIGE !!
@AllArgsConstructor                           //Crea un constructor con todos los datos (Lombok)
public class Habitacion {

    @Id         //Asigna este atributo como clave primaria cuando lo pase a tabla en la BD
    @GeneratedValue(strategy = GenerationType.IDENTITY)         //Hace que sea autoincremental e unico
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)       //Hace que sea obligatorio (no permite nulos)
    private TipoHabitacion tipoHabitacion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private VarianteHabitacion varianteHabitacion;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioBase;

    @Column(nullable = false)
    private boolean disponibilidad = true;         //Se crean todas como disponibles de primeras
}
