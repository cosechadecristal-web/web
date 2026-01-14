package com.api_hidroponia.hidroponia.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.api_hidroponia.hidroponia.service.EmailService;

@Controller
public class ContactoController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/contacto")
    public String enviarContacto(
            @RequestParam String nombre,
            @RequestParam String email,
            @RequestParam String mensaje,
            Model model) {

        String cuerpo = "Nombre: " + nombre + "\nCorreo: " + email + "\nMensaje:\n" + mensaje;

        emailService.enviarCorreo("TU_CORREO@gmail.com", "Nuevo mensaje de contacto", cuerpo);

        model.addAttribute("enviado", true);
        return "index";
    }
}
