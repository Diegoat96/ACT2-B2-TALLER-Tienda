package com.diegovelasquez.tienda.controller;

import com.diegovelasquez.tienda.entity.Categoria;
import com.diegovelasquez.tienda.entity.Pedido;
import com.diegovelasquez.tienda.entity.Producto;
import com.diegovelasquez.tienda.entity.Usuario;
import com.diegovelasquez.tienda.service.CategoriaService;
import com.diegovelasquez.tienda.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/producto")
public class ProductoController {
    private final ProductoService productoService;
    private final CategoriaService categoriaService;
    public ProductoController(ProductoService productoService, CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }


    @GetMapping
    public String lista(Model model) {
        model.addAttribute("productos", productoService.listar());
        model.addAttribute("categorias", categoriaService.listar());
        return "producto";
    }

    @GetMapping("/accion")
    public String procesarAccion(@RequestParam("id") Integer id, @RequestParam("action") String action, RedirectAttributes redirectAttributes) {
        try {
            Producto producto = productoService.obtenerPorId(id);
            redirectAttributes.addFlashAttribute("productoEditar", producto);
            return "redirect:/producto?action=" + action;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "No se encontró el producto.");
            return "redirect:/producto";
        }
    }


    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto,
                          @RequestParam("idCategoria") Integer idCategoria,
                          RedirectAttributes redirectAttributes) {
        try {
            Categoria categoria = categoriaService.obtenerPorId(idCategoria);

            producto.setCategoria(categoria);

            productoService.crear(producto);

            redirectAttributes.addFlashAttribute("mensajeExito", "Producto creado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "Error al crear el producto: " + e.getMessage());
        }
        return "redirect:/producto";
    }


    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Producto producto, @RequestParam("idCategoria") Integer idCategoria, RedirectAttributes redirectAttributes) {
        try {
            Categoria categoria = categoriaService.obtenerPorId(idCategoria);

            producto.setCategoria(categoria);

            productoService.actualizar(producto.getIdProducto(), producto);
            redirectAttributes.addFlashAttribute("mensajeExito", "Producto actualizado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "Error al actualizar el porducto.");
        }
        return "redirect:/producto";
    }


    @PostMapping("/eliminar")
    public String eliminar(@RequestParam("idProducto") Integer id, RedirectAttributes redirectAttributes) {
        try {
            productoService.eliminar(id);
            redirectAttributes.addFlashAttribute("mensajeExito", "Producto eliminado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "No se pudo eliminar el producto.");
        }
        return "redirect:/producto";
    }

}
