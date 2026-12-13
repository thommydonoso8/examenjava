package cl.duoc.lavapuentealto.controller;

import cl.duoc.lavapuentealto.dao.ClienteDAOImpl;
import cl.duoc.lavapuentealto.model.*;
import cl.duoc.lavapuentealto.repository.ClienteRepository;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.Modality;
import java.io.IOException;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import java.time.LocalDate;
import java.util.List;

public class FormularioController {
    @FXML private TextField txtCodigo, txtDescripcion, txtCantidad, txtKg;
    @FXML private ComboBox<String> comboBoxTipo, comboBoxCliente, comboBoxEstado;
    @FXML private ComboBox<String> comboBoxTela, comboBoxPlazas, comboBoxTemporada;
    @FXML private DatePicker fechaIngreso;
    @FXML private VBox vboxRopa, vboxCobertor;
    @FXML private Button buttonRegistrar, buttonModificar, buttonEliminar;
    @FXML private Label labelTitulo;

    private PedidoController principal;
    private final ClienteRepository clientesRepo = new ClienteRepository(new ClienteDAOImpl());
    private List<Cliente> clientes;
    private Pedido seleccionado;

    void conectar(PedidoController principal) {
        this.principal = principal;
        fechaIngreso.setDayCellFactory(calendario -> new DateCell() {
            @Override
            public void updateItem(LocalDate dia, boolean vacio) {
                super.updateItem(dia, vacio);
                setDisable(vacio || dia == null || dia.isAfter(LocalDate.now()));
            }
        });
        comboBoxTipo.getItems().addAll("Ropa", "Cobertor");
        comboBoxEstado.getItems().addAll("Recibido", "En lavado", "Listo", "Entregado");
        comboBoxTela.getItems().addAll("algodón", "lana", "sintética");
        comboBoxPlazas.getItems().addAll("1 plaza", "2 plazas", "King");
        comboBoxTemporada.getItems().addAll("verano", "invierno", "todo el año");
        cargarClientes();
        limpiar();
    }

    void cargarClientes() {
        clientes = clientesRepo.obtenerClientes();
        comboBoxCliente.getItems().clear();
        for (Cliente c : clientes) {
            comboBoxCliente.getItems().add(c.getNombreCompleto() + " - " + c.getRut());
        }
    }

    @FXML
    private void cambiarTipo() {
        boolean ropa = "Ropa".equals(comboBoxTipo.getValue());
        vboxRopa.setVisible(ropa);
        vboxRopa.setManaged(ropa);
        vboxCobertor.setVisible(!ropa);
        vboxCobertor.setManaged(!ropa);
        txtCodigo.setPromptText(ropa ? "RP0001" : "CB0001");
    }

    void mostrar(Pedido p) {
        seleccionado = p;
        boolean nuevo = p == null;
        labelTitulo.setText(nuevo ? "Nuevo pedido" : "Editar pedido");
        buttonRegistrar.setDisable(!nuevo);
        buttonModificar.setDisable(nuevo);
        buttonEliminar.setDisable(nuevo);
        txtCodigo.setEditable(nuevo);
        comboBoxTipo.setDisable(!nuevo);
        comboBoxEstado.setDisable(nuevo);
        comboBoxCliente.getSelectionModel().clearSelection();
        txtCodigo.setText(nuevo ? "" : p.getCodigo());
        txtDescripcion.setText(nuevo ? "" : p.getDescripcion());
        txtCantidad.setText(nuevo ? "" : String.valueOf(p.getCantidadRopa()));
        fechaIngreso.setValue(nuevo ? LocalDate.now() : p.getFechaIngreso());
        comboBoxEstado.setValue(nuevo ? "Recibido" : p.getEstado());
        txtKg.clear();
        comboBoxTela.setValue(null);
        comboBoxPlazas.setValue(null);
        comboBoxTemporada.setValue(null);
        if (p instanceof PedidoCobertor c) {
            comboBoxTipo.setValue("Cobertor");
            comboBoxPlazas.setValue(c.getPlazas());
            comboBoxTemporada.setValue(c.getTemporada());
        } else {
            comboBoxTipo.setValue("Ropa");
            if (p instanceof PedidoRopa r) {
                txtKg.setText(String.valueOf(r.getKg()));
                comboBoxTela.setValue(r.getTipoTela());
            }
        }
        cambiarTipo();
        if (!nuevo) {
            for (int i = 0; i < clientes.size(); i++) {
                if (clientes.get(i).getRut().equals(p.getCliente().getRut())) {
                    comboBoxCliente.getSelectionModel().select(i);
                    break;
                }
            }
        }
    }

    @FXML
    private void limpiar() {
        principal.quitarSeleccion();
        mostrar(null);
    }

    @FXML
    private void registrarPedido() {
        guardar();
    }

    @FXML
    private void modificarPedido() {
        guardar();
    }

    private void guardar() {
        try {
            int indice = comboBoxCliente.getSelectionModel().getSelectedIndex();
            if (indice < 0) {
                principal.mensaje("Seleccione un cliente.");
                return;
            }
            Cliente cliente = clientes.get(indice);
            String codigo = txtCodigo.getText().trim();
            String descripcion = txtDescripcion.getText();
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());
            LocalDate fecha = fechaIngreso.getValue();
            Pedido pedido;
            if ("Ropa".equals(comboBoxTipo.getValue())) {
                double kg = Double.parseDouble(txtKg.getText().trim().replace(',', '.'));
                pedido = new PedidoRopa(codigo, cliente, fecha, descripcion, cantidad, kg, comboBoxTela.getValue());
            } else {
                pedido = new PedidoCobertor(codigo, cliente, fecha, descripcion, cantidad,
                        comboBoxPlazas.getValue(), comboBoxTemporada.getValue());
            }
            if (seleccionado != null) {
                pedido.setEstado(comboBoxEstado.getValue());
            }
            principal.guardar(pedido, seleccionado == null);
        } catch (NumberFormatException ex) {
            principal.mensaje("Ingrese una cantidad entera y, para ropa, un peso numérico.");
        } catch (IllegalArgumentException ex) {
            principal.mensaje(ex.getMessage());
        }
    }

    @FXML
    private void eliminarPedido() {
        if (seleccionado == null) return;
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Eliminar pedido");
        alerta.setHeaderText("¿Eliminar el pedido " + seleccionado.getCodigo() + "?");
        alerta.setContentText("Esta acción no se puede deshacer.");
        if (alerta.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            principal.eliminar(seleccionado.getCodigo());
        }
    }

    @FXML
    private void nuevoCliente() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/lavapuentealto/view/cliente-view.fxml"));
            Stage ventana = new Stage();
            ventana.setScene(new Scene(loader.load()));
            ventana.setTitle("LavaPuenteAlto | Nuevo cliente");
            ventana.initOwner(comboBoxCliente.getScene().getWindow());
            ventana.initModality(Modality.WINDOW_MODAL);

            ClienteController controller = loader.getController();
            controller.setRepository(clientesRepo);
            ventana.showAndWait();

            Cliente cliente = controller.getRegistrado();
            if (cliente != null) {
                clientes.add(cliente);
                comboBoxCliente.getItems().add(cliente.getNombreCompleto() + " - " + cliente.getRut());
                comboBoxCliente.getSelectionModel().selectLast();
                principal.mensaje("Cliente registrado y seleccionado.");
            }
        } catch (IOException ex) {
            principal.mensaje("No se pudo abrir la ventana de clientes.");
        }
    }

}
