package com.example.lab2.controller;

import com.example.lab2.entity.Trabajador;
import com.example.lab2.repository.SedeRepository;
import com.example.lab2.repository.TrabajadorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/trabajadores")
public class TrabajadorController {

    private final TrabajadorRepository trabajadorRepository;
    private final SedeRepository sedeRepository;

    public TrabajadorController(TrabajadorRepository trabajadorRepository, SedeRepository sedeRepository) {
        this.trabajadorRepository = trabajadorRepository;
        this.sedeRepository = sedeRepository;
    }

    @GetMapping("")
    public String listarTrabajadores(Model model) {
        model.addAttribute("listaTrabajadores", trabajadorRepository.findAll());
        return "trabajadores/lista";
    }

    @GetMapping("/nuevo")
    public String nuevoTrabajador(Model model) {
        model.addAttribute("trabajador", new Trabajador());
        model.addAttribute("listaSedes", sedeRepository.findAll());

        return "trabajadores/form";
    }

    @PostMapping("/guardar")
    public String guardarTrabajador(@ModelAttribute("trabajador") Trabajador trabajador,
                                    RedirectAttributes attr) {

        if (trabajadorRepository.existsById(trabajador.getDni())) {
            attr.addFlashAttribute("msg", "Trabajador editado exitosamente");
        } else {
            attr.addFlashAttribute("msg", "Trabajador creado exitosamente");
        }

        trabajadorRepository.save(trabajador);
        return "redirect:/trabajadores";
    }

    @GetMapping("/editar")
    public String editarTrabajador(@RequestParam("dni") String dni, Model model) {
        Optional<Trabajador> optTrabajador = trabajadorRepository.findById(dni);
        if (optTrabajador.isPresent()) {
            model.addAttribute("trabajador", optTrabajador.get());
            model.addAttribute("listaSedes", sedeRepository.findAll());
        }
        return "trabajadores/form";
    }

    @GetMapping("/borrar")
    public String borrarTrabajador(@RequestParam("dni") String dni,
                                   RedirectAttributes attr) {
        trabajadorRepository.deleteById(dni);
        attr.addFlashAttribute("msg", "Trabajador borrado exitosamente");
        return "redirect:/trabajadores";
    }
}