package com.turrotel.reservas.controllers;

import com.turrotel.reservas.models.Cliente;
import com.turrotel.reservas.models.Rol;
import com.turrotel.reservas.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/registro")
public class RegistroController {

    private final ClienteService clienteService;

    @Autowired
    public RegistroController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public String registro(){
        return "registro";
    }

    @PostMapping
    public String procesarRegistro(
            @ModelAttribute Cliente clienteNuevo,
            @RequestParam("confirmPassword") String confirmPassword,
            Model model
    ){
        if (!clienteNuevo.getPassword().equals(confirmPassword)){
            System.out.println("Error! Las contraseñas no coinciden!");
            return "registro";
        }

        System.out.println("Nuevo cliente recibido: " + clienteNuevo.getNombre() + " " + clienteNuevo.getApellidos());
        System.out.println("Contraseñas validadas correctamente.");

        clienteNuevo.setRol(Rol.valueOf("CLIENTE"));
        clienteService.guardarCliente(clienteNuevo);

        boolean registroExitoso = true;
        model.addAttribute("registroExitoso", registroExitoso);

        return "registro";
    }
}
