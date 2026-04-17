package com.diegovelasquez.tienda.controller;

import com.diegovelasquez.tienda.entity.Categoria;
import com.diegovelasquez.tienda.service.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    // Listar categorías
    @GetMapping
    public String lista(Model model) {
        model.addAttribute("categorias", categoriaService.listar());
        return "categoria";
    }

    // Procesar las acciones (Editar/Eliminar) desde el Radio Button
    @GetMapping("/accion")
    public String procesarAccion(@RequestParam("id") Integer id,
                                 @RequestParam("action") String action,
                                 RedirectAttributes redirectAttributes) {
        try {
            Categoria categoria = categoriaService.obtenerPorId(id);
            redirectAttributes.addFlashAttribute("categoriaEditar", categoria);
            return "redirect:/categoria?action=" + action;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "No se encontró la categoría.");
            return "redirect:/categoria";
        }
    }

    // Guardar nueva categoría
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Categoria categoria, RedirectAttributes redirectAttributes) {
        try {
            categoriaService.crear(categoria);
            redirectAttributes.addFlashAttribute("mensajeExito", "Categoría creada correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "Error al crear la categoría.");
        }
        return "redirect:/categoria";
    }

    // Actualizar categoría existente
    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Categoria categoria, RedirectAttributes redirectAttributes) {
        try {
            categoriaService.actualizar(categoria.getIdCategoria(), categoria);
            redirectAttributes.addFlashAttribute("mensajeExito", "Categoría actualizada correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "Error al actualizar la categoría.");
        }
        return "redirect:/categoria";
    }

    // Eliminar categoría
    @PostMapping("/eliminar")
    public String eliminar(@RequestParam("idCategoria") Integer id, RedirectAttributes redirectAttributes) {
        try {
            categoriaService.eliminar(id);
            redirectAttributes.addFlashAttribute("mensajeExito", "Categoría eliminada correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "No se pudo eliminar la categoría.");
        }
        return "redirect:/categoria";
    }
}