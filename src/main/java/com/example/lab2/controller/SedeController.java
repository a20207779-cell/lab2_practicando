package com.example.lab2.controller;

import com.example.lab2.entity.Sede;
import com.example.lab2.entity.Trabajador;
import com.example.lab2.repository.SedeRepository;
import com.example.lab2.repository.TrabajadorRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/sedes")
public class SedeController {

    private final SedeRepository sedeRepository;
    private final TrabajadorRepository trabajadorRepository;

    public SedeController(SedeRepository sedeRepository, TrabajadorRepository trabajadorRepository) {
        this.sedeRepository = sedeRepository;
        this.trabajadorRepository = trabajadorRepository;
    }

    @GetMapping("")
    public String listarSedes(Model model) {
        model.addAttribute("listaSedes", sedeRepository.findAll());
        return "sedes/lista";
    }

    @GetMapping("/nuevo")
    public String nuevoSede(Model model) {
        model.addAttribute("sede", new Sede());
        model.addAttribute("listaTrabajadores", null);
        return "sedes/form";
    }

    @PostMapping("/guardar")
    public String guardarSede(@ModelAttribute("sede") Sede sede,
                              RedirectAttributes attr) {

        if (sede.getIdsede() == null) {
            attr.addFlashAttribute("msg", "Sede creada exitosamente");
        } else {
            attr.addFlashAttribute("msg", "Sede editada exitosamente");
        }

        sedeRepository.save(sede);
        return "redirect:/sedes";
    }

    @GetMapping("/editar")
    public String editarSede(@RequestParam("id") Integer id, Model model) {
        Optional<Sede> optSede = sedeRepository.findById(id);
        if (optSede.isPresent()) {
            model.addAttribute("sede", optSede.get());
            model.addAttribute("listaTrabajadores", trabajadorRepository.findBySedeIdsede(id));
        }
        return "sedes/form";
    }

    @GetMapping("/borrar")
    public String borrarSede(@RequestParam("id") Integer id,
                             RedirectAttributes attr) {
        sedeRepository.deleteById(id);
        attr.addFlashAttribute("msg", "Sede borrada exitosamente");
        return "redirect:/sedes";
    }
}