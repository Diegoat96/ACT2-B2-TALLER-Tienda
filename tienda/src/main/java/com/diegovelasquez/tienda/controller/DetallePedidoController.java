package com.diegovelasquez.tienda.controller;

import com.diegovelasquez.tienda.entity.Categoria;
import com.diegovelasquez.tienda.entity.DetallePedido;
import com.diegovelasquez.tienda.entity.Pedido;
import com.diegovelasquez.tienda.entity.Producto;
import com.diegovelasquez.tienda.service.DetallePedidoService;
import com.diegovelasquez.tienda.service.PedidoService;
import com.diegovelasquez.tienda.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping ("/detallePedido")
public class DetallePedidoController {
    private final DetallePedidoService detallePedidoService;
    private final PedidoService pedidoService;
    private final ProductoService productoService;


    public DetallePedidoController(DetallePedidoService detallePedidoService, PedidoService pedidoService, ProductoService productoService) {
        this.detallePedidoService = detallePedidoService;
        this.pedidoService = pedidoService;
        this.productoService = productoService;
    }

    // Listar DetalleProducto
    @GetMapping
    public String lista(Model model) {
        model.addAttribute("detallePedido", detallePedidoService.listar());
        model.addAttribute("pedidos", pedidoService.listar());
        model.addAttribute("productos", productoService.listar());
        return "detallePedido";
    }


    @GetMapping("/accion")
    public String procesarAccion(@RequestParam("id") Integer id, @RequestParam("action") String action, RedirectAttributes redirectAttributes) {
        try {
            DetallePedido detallePedido = detallePedidoService.obtenerPorId(id);
            redirectAttributes.addFlashAttribute("detallePedidoEditar", detallePedido);
            return "redirect:/detallePedido?action=" + action;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "No se encontró el detalle del pedido .");
            return "redirect:/detallePedido";
        }
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute DetallePedido detallePedido,
                          @RequestParam("idProducto") Integer idProducto,
                          @RequestParam("idPedido") Integer idPedido,
                          RedirectAttributes redirectAttributes) {
        try {
            Producto producto = productoService.obtenerPorId(idProducto);
            Pedido pedido = pedidoService.obtenerPorId(idPedido);

            detallePedido.setPedido(pedido);
            detallePedido.setProducto(producto);

            detallePedidoService.crear(detallePedido);

            redirectAttributes.addFlashAttribute("mensajeExito", "Producto creado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "Error al crear el producto: " + e.getMessage());
        }
        return "redirect:/detallePedido";
    }

    // Actualizar detalle de pedido existente
    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute DetallePedido detallePedido,@RequestParam("idProducto") Integer idProducto,
                             @RequestParam("idPedido") Integer idPedido,  RedirectAttributes redirectAttributes) {
        try {
            Producto producto = productoService.obtenerPorId(idProducto);
            Pedido pedido = pedidoService.obtenerPorId(idPedido);

            detallePedido.setPedido(pedido);
            detallePedido.setProducto(producto);

            detallePedidoService.actualizar(detallePedido.getIdDetalle(), detallePedido);
            redirectAttributes.addFlashAttribute("mensajeExito", "Detalle pedido actualizado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "Error al actualizar el detalle del pedido.");
        }
        return "redirect:/detallePedido";
    }

    // Eliminar detalle de pedido
    @PostMapping("/eliminar")
    public String eliminar(@RequestParam("idDetallePedido") Integer id, RedirectAttributes redirectAttributes) {
        try {
            detallePedidoService.eliminar(id);
            redirectAttributes.addFlashAttribute("mensajeExito", "Detalle de pedido eliminado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "No se pudo eliminar el detalle del pedido.");
        }
        return "redirect:/detallePedido";
    }

}
