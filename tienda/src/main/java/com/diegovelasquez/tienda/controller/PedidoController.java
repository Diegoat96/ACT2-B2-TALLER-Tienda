package com.diegovelasquez.tienda.controller;

import com.diegovelasquez.tienda.entity.Pedido;
import com.diegovelasquez.tienda.entity.Usuario;
import com.diegovelasquez.tienda.service.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.diegovelasquez.tienda.service.UsuarioService;


@Controller
@RequestMapping("/pedido")
public class PedidoController {
    private final PedidoService pedidoService;
    private final UsuarioService usuarioService;

    public PedidoController(PedidoService pedidoService, UsuarioService usuarioService) {
        this.pedidoService = pedidoService;
        this.usuarioService= usuarioService;
    }

    // Listar pedidos
    @GetMapping
    public String lista(Model model) {
        model.addAttribute("pedidos", pedidoService.listar());
        model.addAttribute("usuarios", usuarioService.listar());
        return "pedido";
    }

    @GetMapping("/accion")
    public String procesarAccion(@RequestParam("id") Integer id,
                                 @RequestParam("action") String action,
                                 RedirectAttributes redirectAttributes) {
        try {
            Pedido pedido = pedidoService.obtenerPorId(id);
            redirectAttributes.addFlashAttribute("pedidoEditar", pedido);
            return "redirect:/pedido?action=" + action;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "No se encontró nigun pedido.");
            return "redirect:/pedido";
        }
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Pedido pedido,
                          @RequestParam("idUsuario") Integer idUsuario,
                          RedirectAttributes redirectAttributes) {
        try {
            Usuario usuario = usuarioService.obtenerPorId(idUsuario);

            pedido.setUsuario(usuario);

            pedidoService.crear(pedido);

            redirectAttributes.addFlashAttribute("mensajeExito", "Pedido creado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "Error al crear el pedido: " + e.getMessage());
        }
        return "redirect:/pedido";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Pedido pedido, @RequestParam("idUsuario") Integer idUsuario,RedirectAttributes redirectAttributes) {
        try {
            Usuario usuario = usuarioService.obtenerPorId(idUsuario);

            pedido.setUsuario(usuario);

            pedidoService.actualizar(pedido.getIdPedido(), pedido);
            redirectAttributes.addFlashAttribute("mensajeExito", "Pedido actualizado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "Error al actualizar el pedido.");
        }
        return "redirect:/pedido";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam("idPedido") Integer id, RedirectAttributes redirectAttributes) {
        try {
            pedidoService.eliminar(id);
            redirectAttributes.addFlashAttribute("mensajeExito", "Pedido eliminado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "No se pudo eliminar el pedido.");
        }
        return "redirect:/pedido";
    }
}
