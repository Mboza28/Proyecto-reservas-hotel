package com.turrotel.reservas.repositories;

import com.turrotel.reservas.models.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long>{

    void removeById(Long id);

    List<Cliente> id(Long id);
}

/* Le pone la etiqueta @Repository a la interfaz indicando que es un repositorio.
   Es decir esta interfaz será la encargada del acceso a la tabla Clientes de la BBDD.

   Hereda toda la clase JpaRepository con sus metodos como save(), findAll(), findById()....

   Para esto tenemos que pasarle la clase que queremos gestionar Cliente de los models que es una @Entity
   y tabla de la BBDD y hacerlo a traves de su clave primaria ID que es un Long */
