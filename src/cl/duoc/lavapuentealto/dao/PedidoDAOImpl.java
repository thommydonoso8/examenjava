package cl.duoc.lavapuentealto.dao;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import cl.duoc.lavapuentealto.model.Cliente;
import cl.duoc.lavapuentealto.model.PedidoRopa;
import cl.duoc.lavapuentealto.model.PedidoCobertor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.sql.ResultSet;
import cl.duoc.lavapuentealto.model.Pedido;
import cl.duoc.lavapuentealto.utils.Conexion;

import java.sql.Connection;
import java.util.List;

public class PedidoDAOImpl implements PedidoDAO{
    private Connection coneLocal;

    public PedidoDAOImpl() {
        Conexion conexion = new Conexion();
        this.coneLocal = conexion.getCone();
    }

    @Override
    public boolean eliminarPedido(String codigo) {
        boolean resp=false;
        try{
            String sql="DELETE FROM pedido WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            int i = ps.executeUpdate();
            if (i >0){
                resp=true;
            }
            ps.close();
        }catch(Exception ex){
            System.err.println(ex.getMessage());
        }
        return resp;

    }

    @Override
    public boolean agregarPedido(Pedido p) {
        boolean resp = false;
        try{
          String sql ="INSERT INTO pedido VALUES (?,?,?,?,?,?,?,?,?,?,?)";
          PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getCliente().getRut());
            ps.setString(3, p.getDescripcion());
            ps.setInt(4, p.getCantidadRopa());
            ps.setDate(5, java.sql.Date.valueOf(p.getFechaIngreso()));
            ps.setString(6, p.getEstado());
            if (p instanceof PedidoRopa) {
                PedidoRopa ropa = (PedidoRopa) p;
                ps.setString(7, "Ropa");
                ps.setDouble(8, ropa.getKg());
                ps.setString(9, ropa.getTipoTela());
                ps.setNull(10, java.sql.Types.VARCHAR);
                ps.setNull(11, java.sql.Types.VARCHAR);
            } else if (p instanceof PedidoCobertor) {
                PedidoCobertor cobertor = (PedidoCobertor) p;

                ps.setString(7, "Cobertor");
                ps.setNull(8, java.sql.Types.DOUBLE);
                ps.setNull(9, java.sql.Types.VARCHAR);
                ps.setString(10, cobertor.getPlazas());
                ps.setString(11, cobertor.getTemporada());


            }
            int i = ps.executeUpdate();

            if (i > 0) {
                resp = true;
            }

            ps.close();
        }catch(Exception ex){
            System.err.println(ex.getMessage());
        }
        return resp;
    }

    @Override
    public boolean modificarPedido(Pedido p) {
        boolean resp = false;
        try{
            String sql = "UPDATE pedido SET rut_cliente=?, descripcion=?, cantidad_ropa=?, fecha_ingreso=?, estado=?, tipo=?, kg=?, tipo_tela=?, plazas=?, temporada=? WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, p.getCliente().getRut());
            ps.setString(2, p.getDescripcion());
            ps.setInt(3, p.getCantidadRopa());
            ps.setDate(4, java.sql.Date.valueOf(p.getFechaIngreso()));
            ps.setString(5, p.getEstado());
            if (p instanceof PedidoRopa) {
                PedidoRopa ropa = (PedidoRopa) p;

                ps.setString(6, "Ropa");
                ps.setDouble(7, ropa.getKg());
                ps.setString(8, ropa.getTipoTela());
                ps.setNull(9, java.sql.Types.VARCHAR);
                ps.setNull(10, java.sql.Types.VARCHAR);

            } else if (p instanceof PedidoCobertor) {
                PedidoCobertor cobertor = (PedidoCobertor) p;

                ps.setString(6, "Cobertor");
                ps.setNull(7, java.sql.Types.DOUBLE);
                ps.setNull(8, java.sql.Types.VARCHAR);
                ps.setString(9, cobertor.getPlazas());
                ps.setString(10, cobertor.getTemporada());

            }
            ps.setString(11, p.getCodigo());
            int i = ps.executeUpdate();

            if (i > 0) {
                resp = true;
            }

            ps.close();

        }catch(Exception ex){
            System.err.println(ex.getMessage());
        }
        return resp;
    }

    @Override
    public List<Pedido> obtenerPedidos() {
        List<Pedido> lista = new ArrayList<>();

        try {
            String sql = "SELECT p.*, c.nombre_completo, c.telefono FROM pedido p INNER JOIN cliente c ON p.rut_cliente = c.rut";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String codigo = rs.getString("codigo");
                String descripcion = rs.getString("descripcion");
                int cantidadRopa = rs.getInt("cantidad_ropa");
                LocalDate fechaIngreso = rs.getDate("fecha_ingreso").toLocalDate();
                String estado = rs.getString("estado");
                String tipo = rs.getString("tipo");

                String rut = rs.getString("rut_cliente");
                String nombre = rs.getString("nombre_completo");
                String telefono = rs.getString("telefono");

                Cliente cliente = new Cliente(rut, nombre, telefono);
                if (tipo.equals("Ropa")) {
                    double kg = rs.getDouble("kg");
                    String tipoTela = rs.getString("tipo_tela");

                    PedidoRopa ropa = new PedidoRopa(
                            codigo, cliente, fechaIngreso,
                            descripcion, cantidadRopa, kg, tipoTela
                    );

                    ropa.setEstado(estado);
                    lista.add(ropa);
                }else if (tipo.equals("Cobertor")) {
                String plazas = rs.getString("plazas");
                String temporada = rs.getString("temporada");

                PedidoCobertor cobertor = new PedidoCobertor(
                        codigo, cliente, fechaIngreso,
                        descripcion, cantidadRopa, plazas, temporada
                );

                    cobertor.setEstado(estado);
                    lista.add(cobertor);
            }
            }
            rs.close();
            ps.close();
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }

        return lista;
    }

    @Override
    public Pedido obtenerPedido(String codigo) {
        Pedido pedido = null;

        try {
            String sql = "SELECT p.*, c.nombre_completo, c.telefono FROM pedido p INNER JOIN cliente c ON p.rut_cliente = c.rut WHERE p.codigo = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String descripcion = rs.getString("descripcion");
                int cantidadRopa = rs.getInt("cantidad_ropa");
                LocalDate fechaIngreso = rs.getDate("fecha_ingreso").toLocalDate();
                String estado = rs.getString("estado");
                String tipo = rs.getString("tipo");

                String rut = rs.getString("rut_cliente");
                String nombre = rs.getString("nombre_completo");
                String telefono = rs.getString("telefono");

                Cliente cliente = new Cliente(rut, nombre, telefono);
                if (tipo.equals("Ropa")) {
                    double kg = rs.getDouble("kg");
                    String tipoTela = rs.getString("tipo_tela");

                    pedido = new PedidoRopa(
                            codigo, cliente, fechaIngreso,
                            descripcion, cantidadRopa, kg, tipoTela
                    );

                } else if (tipo.equals("Cobertor")) {
                    String plazas = rs.getString("plazas");
                    String temporada = rs.getString("temporada");

                    pedido = new PedidoCobertor(
                            codigo, cliente, fechaIngreso,
                            descripcion, cantidadRopa, plazas, temporada
                    );

                }
                if (pedido != null) {
                    pedido.setEstado(estado);
                }
            }

            rs.close();
            ps.close();
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }

        return pedido;
    }
}
