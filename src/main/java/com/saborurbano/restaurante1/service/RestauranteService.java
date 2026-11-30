package com.saborurbano.restaurante1.service;

import com.saborurbano.restaurante1.model.Categoria;
import com.saborurbano.restaurante1.model.Cliente;
import com.saborurbano.restaurante1.model.Producto;
import com.saborurbano.restaurante1.repository.CategoriaRepository;
import com.saborurbano.restaurante1.repository.ClienteRepository;
import com.saborurbano.restaurante1.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RestauranteService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    // --- CATEGORÍAS ---
    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    public void guardarCategoria(Categoria categoria) {
        categoriaRepository.save(categoria);
    }

    public Optional<Categoria> buscarCategoriaPorId(Long id) {
        return categoriaRepository.findById(id);
    }

    public void eliminarCategoria(Long id) {
        categoriaRepository.deleteById(id);
    }

    // --- PRODUCTOS ---
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    public void guardarProducto(Producto producto) throws Exception {
        if (producto.getPrecio() == null || producto.getPrecio() <= 0) {
            throw new Exception("El precio del producto debe ser mayor a cero.");
        }
        productoRepository.save(producto);
    }

    public Optional<Producto> buscarProductoPorId(Long id) {
        return productoRepository.findById(id);
    }

    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }

    // --- CLIENTES ---
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    public void guardarCliente(Cliente cliente) {
        clienteRepository.save(cliente);
    }

    public Optional<Cliente> buscarClientePorId(Long id) {
        return clienteRepository.findById(id);
    }

    public void eliminarCliente(Long id) {
        clienteRepository.deleteById(id);
    }
}