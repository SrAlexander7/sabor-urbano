package com.saborurbano.restaurante1.service;

import com.saborurbano.restaurante1.model.DetallePedido;
import com.saborurbano.restaurante1.model.Pedido;
import com.saborurbano.restaurante1.model.Producto;
import com.saborurbano.restaurante1.repository.PedidoRepository;
import com.saborurbano.restaurante1.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    public Optional<Pedido> buscarPedidoPorId(Long id) {
        return pedidoRepository.findById(id);
    }

    public Pedido guardarPedido(Pedido pedido, List<DetallePedido> detalles) throws Exception {
        if (detalles == null || detalles.isEmpty()) {
            throw new Exception("Todo pedido debe contener al menos un producto.");
        }

        double totalGeneral = 0.0;
        pedido.setFecha(LocalDateTime.now());
        pedido.setEstado("Pendiente"); // Estado inicial por defecto

        for (DetallePedido detalle : detalles) {
            Producto producto = productoRepository.findById(detalle.getProducto().getId())
                    .orElseThrow(() -> new Exception("Producto no encontrado."));

            // Reglas de negocio del laboratorio
            if (!producto.getDisponible()) {
                throw new Exception("El producto " + producto.getNombre() + " no está disponible.");
            }
            if (detalle.getCantidad() <= 0) {
                throw new Exception("La cantidad de cada producto debe ser mayor a cero.");
            }
            if (producto.getPrecio() <= 0) {
                throw new Exception("El precio unitario debe ser mayor a cero.");
            }

            detalle.setPrecioUnitario(producto.getPrecio());
            double subtotal = detalle.getCantidad() * producto.getPrecio();
            detalle.setSubtotal(subtotal);
            detalle.setPedido(pedido);

            totalGeneral += subtotal;
        }

        pedido.setTotal(totalGeneral);
        pedido.setDetalles(detalles);

        return pedidoRepository.save(pedido);
    }

    public void actualizarEstadoPedido(Long id, String nuevoEstado) throws Exception {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new Exception("Pedido no encontrado."));
        pedido.setEstado(nuevoEstado);
        pedidoRepository.save(pedido);
    }
}