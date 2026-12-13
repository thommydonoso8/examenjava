package cl.duoc.lavapuentealto.repository;

import cl.duoc.lavapuentealto.dao.PedidoDAO;
import cl.duoc.lavapuentealto.model.Pedido;
import java.util.List;

public class PedidoRepository {

    private PedidoDAO dao;

    public PedidoRepository(PedidoDAO dao) {
        this.dao = dao;
    }

    public boolean eliminarPedido(String codigo) {
        return dao.eliminarPedido(codigo);
    }

    public boolean agregarPedido(Pedido p) {
        p.validarFechaIngreso();
        return dao.agregarPedido(p);
    }

    public boolean modificarPedido(Pedido p) {
        p.validarFechaIngreso();
        return dao.modificarPedido(p);
    }

    public List<Pedido> obtenerPedidos() {
        return dao.obtenerPedidos();
    }

    public Pedido obtenerPedido(String codigo) {
        return dao.obtenerPedido(codigo);
    }
}