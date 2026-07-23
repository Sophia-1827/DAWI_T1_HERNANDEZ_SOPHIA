package com.cibertec.DAWI_T1_HERNANDEZ_SOPHIA.controllers;

import com.cibertec.DAWI_T1_HERNANDEZ_SOPHIA.models.Trabajador;
import com.cibertec.DAWI_T1_HERNANDEZ_SOPHIA.services.ITrabajadorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping ("/trabajador")
public class TrabajadorController {
    private final ITrabajadorService iTrabajadorService;

    @GetMapping({"", "/listado"})
    public String listado(@RequestParam(name = "texto", required = false) String texto, Model model) {
        model.addAttribute("trabajadores", iTrabajadorService.buscarTrabajadores(texto));
        model.addAttribute("texto", texto);
        return "listadoHernandez";
    }
    // Muestra el formulario vacio para un trabajador nuevo
    @GetMapping("/registro")
    public String registro(Model model) {
        model.addAttribute("trabajador", new Trabajador());
        model.addAttribute("ruta", "/trabajador/guardar");
        return "registroHernandez";
    }

    @GetMapping("/registro/{id}")
    public String editar(@PathVariable("id") Integer id, Model model) {
        Trabajador trabajador = iTrabajadorService.getTrabajadorById(id);
        model.addAttribute("trabajador", trabajador);
        model.addAttribute("ruta", "/trabajador/actualizar/" + id);
        return "registroHernandez";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("trabajador") Trabajador trabajador,
                          BindingResult bindingResult,
                          Model model,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("ruta", "/trabajador/guardar");
            return "registroHernandez";
        }
        iTrabajadorService.saveTrabajador(trabajador);
        redirectAttributes.addFlashAttribute("mensajeExito", "Trabajador registrado correctamente");
        return "redirect:/trabajador/listado";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable("id") Integer id,
                             @Valid @ModelAttribute("trabajador") Trabajador trabajador,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("ruta", "/trabajador/actualizar/" + id);
            return "registroHernandez";
        }
        iTrabajadorService.updateTrabajador(id, trabajador);
        redirectAttributes.addFlashAttribute("mensajeExito", "Trabajador actualizado correctamente");
        return "redirect:/trabajador/listado";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        iTrabajadorService.deleteTrabajador(id);
        redirectAttributes.addFlashAttribute("mensajeExito", "Trabajador eliminado correctamente");
        return "redirect:/trabajador/listado";
    }

}
