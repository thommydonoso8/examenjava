package cl.duoc.lavapuentealto.repository;

import cl.duoc.lavapuentealto.dao.PedidoDAO;
import cl.duoc.lavapuentealto.model.Pedido;
import java.util.List;
import java.util.HashMap;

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
        List<Pedido> pedidos = dao.obtenerPedidos();
        HashMap<String, Integer> cantidades = new HashMap<>();

        // Contar por RUT antes de filtrar la tabla, incluyendo pedidos entregados.
        for (Pedido p : pedidos) {
            String rut = p.getCliente().getRut();
            cantidades.put(rut, cantidades.getOrDefault(rut, 0) + 1);
        }
        for (Pedido p : pedidos) {
            String rut = p.getCliente().getRut();
            p.setDescuento(cantidades.get(rut) >= 3);
        }
        return pedidos;
    }

    public Pedido obtenerPedido(String codigo) {
        for (Pedido p : obtenerPedidos()) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }
}