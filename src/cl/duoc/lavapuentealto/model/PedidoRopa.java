package cl.duoc.lavapuentealto.model;

import java.time.LocalDate;

public class PedidoRopa extends Pedido {
    private final double kg;
    private final String tipoTela;

    public PedidoRopa(String codigo, Cliente cliente, LocalDate fechaIngreso,
                      String descripcion, int cantidadRopa, double kg, String tipoTela) {
        super(codigo, "RP", cliente, fechaIngreso, descripcion, cantidadRopa);
        if (!Double.isFinite(kg) || kg < 1 || kg > 15) {
            throw new IllegalArgumentException("Los kilos deben estar entre 1 y 15.");
        }
        if (!"algodón".equals(tipoTela) && !"lana".equals(tipoTela) && !"sintética".equals(tipoTela)) {
            throw new IllegalArgumentException("Seleccione algodón, lana o sintética.");
        }
        this.kg = kg;
        this.tipoTela = tipoTela;
    }

    public double getKg() {
        return kg;
    }

    public String getTipoTela() {
        return tipoTela;
    }

    @Override
    public double calcularCosto() {
        return kg * 2500;
    }
}
