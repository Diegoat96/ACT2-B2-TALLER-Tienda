package com.diegovelasquez.tienda.controller;

import com.diegovelasquez.tienda.entity.Usuario;
import com.diegovelasquez.tienda.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@Validated
@RequestMapping("/usuario")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }


    @GetMapping
    public String lista(Model model) {
        model.addAttribute("usuario", usuarioService.listar());
        return "usuario";

    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Usuario usuario, RedirectAttributes redirectAttributes) {
        try {
            usuarioService.crear(usuario);
            redirectAttributes.addFlashAttribute("mensajeExito", "Usuario creado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "Error al crear el usuario.");
        }
        return "redirect:/usuario";
    }

    @GetMapping("/accion")
    public String procesarAccion(@RequestParam("id") Integer id, @RequestParam("action") String action, RedirectAttributes redirectAttributes) {

        Usuario usuario = usuarioService.obtenerPorId(id);
        if (usuario != null) {
            redirectAttributes.addFlashAttribute("usuarioEditar", usuario);
            return "redirect:/usuario?action=" + action;
        }
        redirectAttributes.addFlashAttribute("mensajeError", "No se encontró el usuario.");
        return "redirect:/usuario";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Usuario usuario, RedirectAttributes redirectAttributes) {
        try {
            // Pasamos el ID y el objeto como pide tu interfaz
            usuarioService.actualizar(usuario.getIdUsuario(), usuario);
            redirectAttributes.addFlashAttribute("mensajeExito", "Usuario actualizado.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "Error al actualizar.");
        }
        return "redirect:/usuario";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam("idUsuario") Integer id, RedirectAttributes redirectAttributes) {
        try {
            usuarioService.eliminar(id);
            redirectAttributes.addFlashAttribute("mensajeExito", "Usuario eliminado.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "No se pudo eliminar.");
        }
        return "redirect:/usuario";
    }

}
