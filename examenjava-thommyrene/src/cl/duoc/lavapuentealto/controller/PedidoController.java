package cl.duoc.lavapuentealto.controller;

import cl.duoc.lavapuentealto.dao.PedidoDAOImpl;
import cl.duoc.lavapuentealto.model.Pedido;
import cl.duoc.lavapuentealto.model.PedidoRopa;
import cl.duoc.lavapuentealto.repository.PedidoRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class PedidoController {
    @FXML private TextField txtBuscar;
    @FXML private Label lblCantidad, labelMensaje;
    @FXML private FormularioController formularioController;
    @FXML private TableView<Pedido> tablaPedidos;
    @FXML private TableColumn<Pedido, String> colCodigo, colTipo, colCliente, colEstado, colSecado, colDescuento, colCosto;

    private final PedidoRepository repository = new PedidoRepository(new PedidoDAOImpl());
    private final NumberFormat formato = NumberFormat.getNumberInstance(Locale.forLanguageTag("es-CL"));
    private List<Pedido> pedidos;

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCodigo()));
        colTipo.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue() instanceof PedidoRopa ? "Ropa" : "Cobertor"));
        colCliente.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCliente().getNombreCompleto()));
        colEstado.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEstado()));
        colSecado.setCellValueFactory(d -> new SimpleStringProperty(
                formato.format(d.getValue().calcularHorasSecado()) + " h"));
        colDescuento.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().tieneDescuento() ? "10 %" : "0 %"));
        colCosto.setCellValueFactory(d -> new SimpleStringProperty(
                "$" + formato.format(d.getValue().calcularCostoFinal())));
        tablaPedidos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        txtBuscar.textProperty().addListener((campo, anterior, nuevo) -> buscar());
        formularioController.conectar(this);
        tablaPedidos.getSelectionModel().selectedItemProperty().addListener((campo, anterior, nuevo) -> {
            if (nuevo != null || anterior != null) formularioController.mostrar(nuevo);
        });
        actualizar();
    }

    @FXML
    private void actualizar() {
        pedidos = repository.obtenerPedidos();
        buscar();
    }

    @FXML
    private void buscar() {
        String texto = txtBuscar.getText().trim().toLowerCase(Locale.ROOT);
        tablaPedidos.getItems().clear();
        for (Pedido p : pedidos) {
            String nombre = p.getCliente().getNombreCompleto().toLowerCase(Locale.ROOT);
            if (p.getCodigo().toLowerCase(Locale.ROOT).contains(texto) || nombre.contains(texto)) {
                tablaPedidos.getItems().add(p);
            }
        }
        tablaPedidos.sort();
        lblCantidad.setText("Mostrando " + tablaPedidos.getItems().size() + " de " + pedidos.size());
    }

    void quitarSeleccion() {
        tablaPedidos.getSelectionModel().clearSelection();
    }

    void mensaje(String texto) {
        labelMensaje.setText(texto);
    }

    @FXML
    private void listarTodos() {
        quitarSeleccion();
        txtBuscar.clear();
        formularioController.cargarClientes();
        formularioController.mostrar(null);
        actualizar();
        mensaje("Listado actualizado.");
    }

    void guardar(Pedido p, boolean nuevo) {
        boolean guardado;
        if (nuevo) {
            guardado = repository.agregarPedido(p);
        } else {
            guardado = repository.modificarPedido(p);
        }
        if (guardado) {
            listarTodos();
            mensaje("Pedido " + p.getCodigo() + " guardado.");
        } else {
            mensaje("No se pudo guardar. Revise el código y la conexión.");
        }
    }

    void eliminar(String codigo) {
        if (repository.eliminarPedido(codigo)) {
            listarTodos();
            mensaje("Pedido " + codigo + " eliminado.");
        } else {
            mensaje("No se pudo eliminar el pedido.");
        }
    }
}
