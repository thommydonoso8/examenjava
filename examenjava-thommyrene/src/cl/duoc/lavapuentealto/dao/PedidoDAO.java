package cl.duoc.lavapuentealto.dao;

import cl.duoc.lavapuentealto.model.Pedido;

import java.util.List;

public interface PedidoDAO {

    boolean eliminarPedido(String codigo);

    boolean agregarPedido(Pedido p);
    boolean modificarPedido(Pedido p);
    List<Pedido> obtenerPedidos();
    Pedido obtenerPedido(String codigo);
}