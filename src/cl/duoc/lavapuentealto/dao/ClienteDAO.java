package cl.duoc.lavapuentealto.dao;

import cl.duoc.lavapuentealto.model.Cliente;
import java.util.List;

public interface ClienteDAO {

    boolean agregarCliente(Cliente c);

    Cliente obtenerCliente(String rut);

    List<Cliente> obtenerClientes();

}