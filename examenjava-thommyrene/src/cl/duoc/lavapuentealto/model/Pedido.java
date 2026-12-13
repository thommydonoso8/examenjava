package cl.duoc.lavapuentealto.model;

import java.time.LocalDate;

public abstract class Pedido implements Secable {
    private final String codigo;
    protected Cliente cliente;
    protected LocalDate fechaIngreso;
    protected String descripcion;
    protected int cantidadRopa;
    protected String estado;

    protected Pedido(String codigo, String prefijo, Cliente cliente, LocalDate fechaIngreso,
                     String descripcion, int cantidadRopa) {
        if (codigo == null || codigo.length() != 6 || !codigo.startsWith(prefijo)) {
            throw new IllegalArgumentException("Ingrese el prefijo del pedido y cuatro dígitos.");
        }
        for (int i = 2; i < codigo.length(); i++) {
            if (codigo.charAt(i) < '0' || codigo.charAt(i) > '9') {
                throw new IllegalArgumentException("El código debe terminar en cuatro dígitos.");
            }
        }
        this.codigo = codigo;
        setCliente(cliente);
        setFechaIngreso(fechaIngreso);
        setDescripcion(descripcion);
        setCantidadRopa(cantidadRopa);
        this.estado = "Recibido";
    }

    public String getCodigo() {
        return codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Ingrese un cliente.");
        }
        this.cliente = cliente;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        if (fechaIngreso == null) {
            throw new IllegalArgumentException("Ingrese la fecha.");
        }
        this.fechaIngreso = fechaIngreso;
    }

    public void validarFechaIngreso() {
        if (fechaIngreso.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de ingreso debe ser hoy o una fecha anterior.");
        }
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("Ingrese la descripción.");
        }
        if (descripcion.trim().length() > 200) {
            throw new IllegalArgumentException("Use hasta 200 caracteres para la descripción.");
        }
        this.descripcion = descripcion.trim();
    }

    public int getCantidadRopa() {
        return cantidadRopa;
    }

    public void setCantidadRopa(int cantidadRopa) {
        if (cantidadRopa < 1 || cantidadRopa > 50) {
            throw new IllegalArgumentException("La cantidad de ropa debe estar entre 1 y 50.");
        }
        this.cantidadRopa = cantidadRopa;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (!"Recibido".equals(estado) &&
                !"En lavado".equals(estado) &&
                !"Listo".equals(estado) &&
                !"Entregado".equals(estado)) {
            throw new IllegalArgumentException("Estado inválido.");
        }

        this.estado = estado;
    }

    public boolean isEntregado() {
        return "Entregado".equals(estado);
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "codigo=" + codigo +
                ", cliente=" + cliente +
                ", fechaIngreso=" + fechaIngreso +
                ", descripcion=" + descripcion +
                ", cantidadRopa=" + cantidadRopa +
                ", estado=" + estado +
                '}';
    }

    public abstract double calcularCosto();

    private boolean descuento;

    public void setDescuento(boolean descuento) {
        this.descuento = descuento;
    }

    public boolean tieneDescuento() {
        return descuento;
    }

    public double calcularCostoFinal() {
        if (descuento) {
            return calcularCosto() * 0.90;
        }
        return calcularCosto();
    }
}
