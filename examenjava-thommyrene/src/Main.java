import cl.duoc.lavapuentealto.dao.ClienteDAOImpl;
import cl.duoc.lavapuentealto.dao.PedidoDAOImpl;
import cl.duoc.lavapuentealto.model.Cliente;
import cl.duoc.lavapuentealto.model.Pedido;
import cl.duoc.lavapuentealto.repository.ClienteRepository;
import cl.duoc.lavapuentealto.repository.PedidoRepository;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ClienteRepository clienteRepository = new ClienteRepository(new ClienteDAOImpl());
        PedidoRepository pedidoRepository = new PedidoRepository(new PedidoDAOImpl());

        List<Cliente> clientes = clienteRepository.obtenerClientes();
        List<Pedido> pedidos = pedidoRepository.obtenerPedidos();

        System.out.println("CLIENTES (" + clientes.size() + ")");
        for (Cliente c : clientes) {
            System.out.println(c.getNombreCompleto());
        }

        System.out.println("\nPEDIDOS (" + pedidos.size() + ")");
        for (Pedido p : pedidos) {
            System.out.println(p.getCodigo() + " - " + p.getCliente().getNombreCompleto()
                    + " - " + p.getDescripcion() + " - " + p.getEstado());
        }
    }
}
