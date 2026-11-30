package com.saborurbano.restaurante1.controller;

import com.saborurbano.restaurante1.model.Categoria;
import com.saborurbano.restaurante1.model.Cliente;
import com.saborurbano.restaurante1.model.Producto;
import com.saborurbano.restaurante1.service.RestauranteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RestauranteController {

    @Autowired
    private RestauranteService restauranteService;

    // --- PÁGINA DE INICIO ---
    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    // --- MÓDULO CATEGORÍAS ---
    @GetMapping("/categorias")
    public String listarCategorias(Model model) {
        model.addAttribute("categorias", restauranteService.listarCategorias());
        model.addAttribute("categoria", new Categoria());
        return "categorias";
    }

    @PostMapping("/categorias/guardar")
    public String guardarCategoria(@ModelAttribute Categoria categoria, RedirectAttributes redirect) {
        restauranteService.guardarCategoria(categoria);
        redirect.addFlashAttribute("mensaje", "Categoría guardada con éxito.");
        return "redirect:/categorias";
    }

    @GetMapping("/categorias/eliminar/{id}")
    public String eliminarCategoria(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            restauranteService.eliminarCategoria(id);
            redirect.addFlashAttribute("mensaje", "Categoría eliminada con éxito.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "No se puede eliminar la categoría porque tiene productos asociados.");
        }
        return "redirect:/categorias";
    }

    // --- MÓDULO PRODUCTOS ---
    @GetMapping("/productos")
    public String listarProductos(Model model) {
        model.addAttribute("productos", restauranteService.listarProductos());
        model.addAttribute("categorias", restauranteService.listarCategorias());
        model.addAttribute("producto", new Producto());
        return "productos";
    }

    @PostMapping("/productos/guardar")
    public String guardarProducto(@ModelAttribute Producto producto, RedirectAttributes redirect) {
        try {
            restauranteService.guardarProducto(producto);
            redirect.addFlashAttribute("mensaje", "Producto guardado con éxito.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/productos";
    }

    @GetMapping("/productos/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id, RedirectAttributes redirect) {
        restauranteService.eliminarProducto(id);
        redirect.addFlashAttribute("mensaje", "Producto eliminado con éxito.");
        return "redirect:/productos";
    }

    // --- MÓDULO CLIENTES ---
    @GetMapping("/clientes")
    public String listarClientes(Model model) {
        model.addAttribute("clientes", restauranteService.listarClientes());
        model.addAttribute("cliente", new Cliente());
        return "clientes";
    }

    @PostMapping("/clientes/guardar")
    public String guardarCliente(@ModelAttribute Cliente cliente, RedirectAttributes redirect) {
        restauranteService.guardarCliente(cliente);
        redirect.addFlashAttribute("mensaje", "Cliente guardado con éxito.");
        return "redirect:/clientes";
    }

    @GetMapping("/clientes/eliminar/{id}")
    public String eliminarCliente(@PathVariable Long id, RedirectAttributes redirect) {
        restauranteService.eliminarCliente(id);
        redirect.addFlashAttribute("mensaje", "Cliente eliminado con éxito.");
        return "redirect:/clientes";
    }
}