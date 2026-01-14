package com.api_hidroponia.hidroponia.Controller;
import com.api_hidroponia.hidroponia.model.Planta;
import com.api_hidroponia.hidroponia.repository.PlantaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PlantaController {

    private final PlantaRepository plantaRepository;

    public PlantaController(PlantaRepository plantaRepository) {
        this.plantaRepository = plantaRepository;
    }

    @GetMapping("/")
    public String redirigir() {
        return "redirect:/hidroponia";
    }

    @GetMapping("/hidroponia")
    public String inicio(Model model) {
        model.addAttribute("plantas", plantaRepository.findAll());
        return "index";
    }

    @SuppressWarnings("null")
    @PostMapping("/agregar")
    public String agregarPlanta(@ModelAttribute Planta planta) {
        plantaRepository.save(planta);
        return "redirect:/hidroponia";
    }
    @GetMapping("/lista")
public String lista(Model model) {
    model.addAttribute("plantas", plantaRepository.findAll());
    return "index"; // aquí usas una nueva plantilla Thymeleaf llamada lista.html

}

// MOSTRAR FORMULARIO PARA EDITAR
    @SuppressWarnings("null")

@GetMapping("/editar/{id}")
public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
    Planta planta = plantaRepository.findById(id).orElse(null);
    model.addAttribute("planta", planta);
    return "editar";   // ✅ AQUÍ VA EL CAMBIO
}


    // ACTUALIZAR
    @SuppressWarnings("null")
    @PostMapping("/actualizar/{id}")
    public String actualizarPlanta(@PathVariable Long id, @ModelAttribute Planta datosActualizados) {
    Planta planta = plantaRepository.findById(id).orElse(null);

    if (planta != null) {
        planta.setNombre(datosActualizados.getNombre());
        planta.setTipo(datosActualizados.getTipo());
        planta.setFechaSiembra(datosActualizados.getFechaSiembra());
        planta.setNivelNutrientes(datosActualizados.getNivelNutrientes());
        plantaRepository.save(planta);
    }

    return "redirect:/hidroponia";
}

    // ELIMINAR
    @SuppressWarnings("null")
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        plantaRepository.deleteById(id);
        return "redirect:/hidroponia";
    }

}

