package com.turrotel.reservas.services;

import com.turrotel.reservas.models.Cliente;
import com.turrotel.reservas.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


//Indico que esta clase es un componente con la lógica de negocio
@Service
public class ClienteService {

    //Declaro el repositorio correspondiente como si fuera un atributo para poder usarlo
    private final ClienteRepository clienteRepository;

    //Uso el constructor para inyectar la dependencia del repositorio. Pasandole el atributo creado anteriormente
    //Con Autowired le digo que hay en el proyecto un repositorio que encaja aqui, lo buscará automaticamente
    @Autowired
    public ClienteService(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    //Metodo para obtener todos los clientes (utilizando el metodo del repositorio para que consulte la BBDD)
    public List<Cliente> obtenerTodos(){
        return clienteRepository.findAll();
    }

    //Metodo para obtener un unico cliente por ID
    public Cliente obtenerCliente(Long id){
        return clienteRepository.findById(id).orElse(null);
    }

    //Metodo para guardar un cliente en la tabla
    public Cliente guardarCliente(Cliente cliente){
        return clienteRepository.save(cliente);
    }

    //Metodo para eliminar un cliente existente por ID
    public void borrarCliente(Long id){
        clienteRepository.removeById(id);
    }

}
