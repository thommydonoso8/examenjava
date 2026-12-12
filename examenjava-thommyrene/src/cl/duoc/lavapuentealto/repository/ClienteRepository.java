package cl.duoc.lavapuentealto.repository;

import cl.duoc.lavapuentealto.dao.ClienteDAO;
import cl.duoc.lavapuentealto.model.Cliente;
import java.util.List;

public class ClienteRepository {

    private ClienteDAO dao;

    public ClienteRepository(ClienteDAO dao) {
        this.dao = dao;
    }

    public boolean agregarCliente(Cliente c) {
        return dao.agregarCliente(c);
    }

    public Cliente obtenerCliente(String rut) {
        return dao.obtenerCliente(rut);
    }

    public List<Cliente> obtenerClientes() {
        return dao.obtenerClientes();
    }
}