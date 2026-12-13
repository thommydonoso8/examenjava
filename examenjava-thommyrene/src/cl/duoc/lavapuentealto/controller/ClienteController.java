package cl.duoc.lavapuentealto.controller;

import cl.duoc.lavapuentealto.model.Cliente;
import cl.duoc.lavapuentealto.repository.ClienteRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ClienteController {
    @FXML private TextField txtRut, txtNombre, txtTelefono;
    @FXML private Label labelMensaje;

    private ClienteRepository repository;
    private Cliente registrado;

    public void setRepository(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente getRegistrado() {
        return registrado;
    }

    @FXML
    private void registrarCliente() {
        try {
            String rut = txtRut.getText().trim().replace(".", "").toUpperCase();
            String telefono = txtTelefono.getText().trim().replace(" ", "");
            Cliente cliente = new Cliente(rut, txtNombre.getText(), telefono);

            if (!rut.matches("[0-9]{7,8}-[0-9K]")) {
                labelMensaje.setText("Ingrese el RUT con guion, por ejemplo 11111111-1.");
                return;
            }
            if (!telefono.matches("[+]?[0-9]{8,14}")) {
                labelMensaje.setText("Ingrese de 8 a 14 dígitos. Puede comenzar con +.");
                return;
            }
            if (repository.obtenerCliente(rut) != null) {
                labelMensaje.setText("Ese RUT ya está registrado. Seleccione el cliente en el pedido.");
                return;
            }
            if (repository.agregarCliente(cliente)) {
                registrado = cliente;
                cerrar();
            } else {
                labelMensaje.setText("No se pudo registrar. Revise la conexión con MySQL.");
            }
        } catch (IllegalArgumentException ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML
    private void cerrar() {
        Stage ventana = (Stage) txtRut.getScene().getWindow();
        ventana.close();
    }
}
