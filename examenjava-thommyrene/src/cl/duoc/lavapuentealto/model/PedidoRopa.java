package cl.duoc.lavapuentealto.model;

import java.time.LocalDate;

public class PedidoRopa extends Pedido {
    private double kg;
    private String tipoTela;

    public PedidoRopa(String codigo, Cliente cliente, LocalDate fechaIngreso,
                      String descripcion, int cantidadRopa, double kg, String tipoTela) {
        super(codigo, "RP", cliente, fechaIngreso, descripcion, cantidadRopa);
        setKg(kg);
        setTipoTela(tipoTela);
    }

    public double getKg() {
        return kg;
    }

    public void setKg(double kg) {
        if (!Double.isFinite(kg) || kg < 1 || kg > 15) {
            throw new IllegalArgumentException("Los kilos deben estar entre 1 y 15.");
        }
        this.kg = kg;
    }

    public String getTipoTela() {
        return tipoTela;
    }

    public void setTipoTela(String tipoTela) {
        if (!"algodón".equals(tipoTela) && !"lana".equals(tipoTela) && !"sintética".equals(tipoTela)) {
            throw new IllegalArgumentException("Seleccione algodón, lana o sintética.");
        }
        this.tipoTela = tipoTela;
    }

    @Override
    public String toString() {
        return super.toString() + "PedidoRopa{" +
                "kg=" + kg +
                ", tipoTela=" + tipoTela +
                '}';
    }

    @Override
    public double calcularHorasSecado() {
        return kg;
    }

    @Override
    public double calcularCosto() {
        return kg * 2500;
    }
}
