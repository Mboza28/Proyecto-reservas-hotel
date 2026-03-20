package com.turrotel.reservas.models;

import java.util.List;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity                                       //Indico que esta clase es una tabla en la BD
@Table(name = "clientes")                     //Indico el nombre que tiene la tabla en la BD
@Data                                         //Crea getters, setters y toString de cada atributo (Lombok)
@NoArgsConstructor                            //Crea un constructor vacio (Lombok) JPA lo EXIGE !!
@AllArgsConstructor                           //Crea un constructor con todos los datos (Lombok)
public class Cliente {

    @Id                                                             //Asigna este atributo como clave primaria cuando lo pase a tabla en la BD
    @GeneratedValue(strategy = GenerationType.IDENTITY)             //Hace que sea autoincremental e unico
    private Long id;

    @Column(nullable = false, length = 40)                 //Hace que sea obligatorio (no permite nulos)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String apellidos;

    @Column(nullable = false, length = 12, unique = true)
    private String dni;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, length = 12)
    private String telefono;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Rol rol;

    @OneToMany(mappedBy = "cliente")
    private List<Reserva> reservaLista;
}
