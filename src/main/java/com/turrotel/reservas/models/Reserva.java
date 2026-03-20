package com.turrotel.reservas.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity                                       //Indico que esta clase es una tabla en la BD
@Table(name = "reservas")                     //Indico el nombre que tiene la tabla en la BD
@Data                                         //Crea getters, setters y toString de cada atributo (Lombok)
@NoArgsConstructor                            //Crea un constructor vacio (Lombok) JPA lo EXIGE !!
@AllArgsConstructor                           //Crea un constructor con todos los datos (Lombok)
public class Reserva {

    @Id         //Asigna este atributo como clave primaria cuando lo pase a tabla en la BD
    @GeneratedValue(strategy = GenerationType.IDENTITY)         //Hace que sea autoincremental e unico
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "id_habitacion", nullable = false)
    private Habitacion habitacion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Regimen regimen;

    @Column(name = "porcentaje_aplicado")
    private Float porcentajeRegimen;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioTotal;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private EstadoReserva estado;

    @Column(nullable = false)
    private LocalDate fechaEntrada;

    @Column(nullable = false)
    private LocalDate fechaSalida;

    @PrePersist
    @PreUpdate
    public void calcularValores() {
        if (this.regimen != null) {
            //Accedemos al metodo del Enum y lo asignamos al atributo de la clase
            this.porcentajeRegimen = this.regimen.getPorcentaje();
        }
    }
}