package com.saborurbano.restaurante1.controller;

import com.saborurbano.restaurante1.model.DetallePedido;
import com.saborurbano.restaurante1.model.Pedido;
import com.saborurbano.restaurante1.model.Producto;
import com.saborurbano.restaurante1.service.PedidoService;
import com.saborurbano.restaurante1.service.RestauranteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private RestauranteService restauranteService;

    @GetMapping
    public String listarPedidos(Model model) {
        model.addAttribute("pedidos", pedidoService.listarPedidos());
        return "pedidos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevoPedidoForm(Model model) {
        model.addAttribute("pedido", new Pedido());
        model.addAttribute("clientes", restauranteService.listarClientes());
        model.addAttribute("productos", restauranteService.listarProductos());
        return "pedidos/nuevo";
    }

    @PostMapping("/guardar")
    public String guardarPedido(@ModelAttribute Pedido pedido,
                                @RequestParam List<Long> productoIds,
                                @RequestParam List<Integer> cantidades,
                                RedirectAttributes redirect) {
        try {
            List<DetallePedido> detalles = new ArrayList<>();
            for (int i = 0; i < productoIds.size(); i++) {
                if (cantidades.get(i) > 0) {
                    DetallePedido detalle = new DetallePedido();
                    Producto producto = new Producto();
                    producto.setId(productoIds.get(i));
                    detalle.setProducto(producto);
                    detalle.setCantidad(cantidades.get(i));
                    detalles.add(detalle);
                }
            }

            pedidoService.guardarPedido(pedido, detalles);
            redirect.addFlashAttribute("mensaje", "Pedido registrado con éxito.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", e.getMessage());
            return "redirect:/pedidos/nuevo";
        }
        return "redirect:/pedidos";
    }

    @PostMapping("/estado/{id}")
    public String cambiarEstado(@PathVariable Long id, @RequestParam String estado, RedirectAttributes redirect) {
        try {
            pedidoService.actualizarEstadoPedido(id, estado);
            redirect.addFlashAttribute("mensaje", "Estado del pedido actualizado.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/pedidos";
    }
}