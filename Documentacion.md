Estas son las historias de usuario que validan los requerimientos funcionales de Sabor Urbano:

HU-01: Gestión de Menú y Productos

Como administrador del restaurante,

Quiero registrar, editar y listar los productos y categorías del menú,

Para mantener la carta actualizada con sus respectivos precios y estados de disponibilidad.

Criterios de aceptación: El sistema debe permitir asignar un código único, nombre, descripción, precio en pesos y asociarlo a una categoría existente.

HU-02: Registro de Clientes

Como cajero o mesero,

Quiero registrar y consultar la información de los clientes,

Para poder asociar sus pedidos de forma organizada.

Criterios de aceptación: Guardar datos básicos como nombre, teléfono y dirección de entrega.

HU-03: Procesamiento y Creación de Pedidos (Transacción Principal)

Como personal de servicio,

Quiero crear un nuevo pedido seleccionando un cliente y varios productos,

Para calcular automáticamente el costo total de la orden y gestionar su estado (Pendiente, En preparación, Entregado).

Criterios de aceptación: El sistema debe validar los ítems seleccionados, calcular subtotales y actualizar el estado transaccional en la base de datos MySQL.