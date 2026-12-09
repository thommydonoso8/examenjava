package cl.duoc.lavapuentealto.model;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Pedido {
    private final String codigo;
    private final Cliente cliente;
    private final LocalDate fechaIngreso;
    private final String descripcion;
    private final int cantidadRopa;
    private EstadoPedido estado;

    protected Pedido(String codigo, String prefijo, Cliente cliente, LocalDate fechaIngreso,
                     String descripcion, int cantidadRopa) {
        if (codigo == null || !codigo.matches(prefijo + "[0-9]{4}")) {
            throw new IllegalArgumentException("El código debe empezar con " + prefijo + " y tener cuatro dígitos.");
        }
        if (cantidadRopa < 1 || cantidadRopa > 50) {
            throw new IllegalArgumentException("La cantidad de ropa debe estar entre 1 y 50.");
        }
        this.codigo = codigo;
        this.cliente = Objects.requireNonNull(cliente, "Ingrese un cliente.");
        this.fechaIngreso = Objects.requireNonNull(fechaIngreso, "Ingrese la fecha.");
        this.descripcion = Objects.requireNonNull(descripcion, "Ingrese la descripción.");
        this.cantidadRopa = cantidadRopa;
        this.estado = EstadoPedido.RECIBIDO;
    }

    public String getCodigo() {
        return codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCantidadRopa() {
        return cantidadRopa;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public boolean isEntregado() {
        return estado == EstadoPedido.ENTREGADO;
    }

    public abstract double calcularCosto();
}
