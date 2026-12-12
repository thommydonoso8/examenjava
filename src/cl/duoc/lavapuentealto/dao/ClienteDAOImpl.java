package cl.duoc.lavapuentealto.dao;
import cl.duoc.lavapuentealto.utils.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import cl.duoc.lavapuentealto.model.Cliente;

import java.util.List;

public class ClienteDAOImpl implements  ClienteDAO{
    private Connection coneLocal;

    public ClienteDAOImpl() {
        Conexion conexion = new Conexion();
        this.coneLocal = conexion.getCone();
    }
    @Override
    public boolean agregarCliente(Cliente c) {
        boolean resp = false;

        try {
            String sql = "INSERT INTO cliente VALUES (?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, c.getRut());
            ps.setString(2, c.getNombreCompleto());
            ps.setString(3, c.getTelefono());
            int i = ps.executeUpdate();

            if (i > 0) {
                resp = true;
            }

            ps.close();

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }

        return resp;
    }
    @Override
    public Cliente obtenerCliente(String rut) {
        Cliente cliente = null;

        try {
            String sql = "SELECT * FROM cliente WHERE rut = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, rut);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String nombre = rs.getString("nombre_completo");
                String telefono = rs.getString("telefono");

                cliente = new Cliente(rut, nombre, telefono);
            }

            rs.close();
            ps.close();

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }

        return cliente;
    }
    @Override
    public List<Cliente> obtenerClientes() {
        List<Cliente> lista = new ArrayList<>();

        try {
            String sql = "SELECT * FROM cliente";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String rut = rs.getString("rut");
                String nombre = rs.getString("nombre_completo");
                String telefono = rs.getString("telefono");

                Cliente cliente = new Cliente(rut, nombre, telefono);

                lista.add(cliente);
            }

            rs.close();
            ps.close();

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }

        return lista;
    }

}
