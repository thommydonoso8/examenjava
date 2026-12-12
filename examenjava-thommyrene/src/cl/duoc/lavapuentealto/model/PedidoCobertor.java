package cl.duoc.lavapuentealto.model;

import java.time.LocalDate;

public class PedidoCobertor extends Pedido {
    private String plazas;
    private String temporada;

    public PedidoCobertor(String codigo, Cliente cliente, LocalDate fechaIngreso,
                      String descripcion, int cantidadRopa, String plazas, String temporada) {
        super(codigo, "CB", cliente, fechaIngreso, descripcion, cantidadRopa);
        setPlazas(plazas);
        setTemporada(temporada);
    }

    public String getPlazas() {
        return plazas;
    }

    public void setPlazas(String plazas) {
        if (!"1 plaza".equals(plazas) && !"2 plazas".equals(plazas) && !"King".equals(plazas)) {
            throw new IllegalArgumentException("Seleccione 1 plaza, 2 plazas o King.");
        }
        this.plazas = plazas;
    }

    public String getTemporada() {
        return temporada;
    }

    public void setTemporada(String temporada) {
        if (!"verano".equals(temporada) && !"invierno".equals(temporada) && !"todo el año".equals(temporada)) {
            throw new IllegalArgumentException("Seleccione verano, invierno o todo el año.");
        }
        this.temporada = temporada;
    }

    @Override
    public String toString() {
        return super.toString() + "PedidoCobertor{" +
                "plazas=" + plazas +
                ", temporada=" + temporada +
                '}';
    }

    @Override
    public double calcularHorasSecado() {
        int horasBase = 4;
        if (plazas.equals("1 plaza")) {
            return horasBase + 1;
        } else if (plazas.equals("2 plazas")) {
            return horasBase + 2;
        } else {
            return horasBase + 3;
        }
    }

    @Override
    public double calcularCosto() {
        if (plazas.equals("1 plaza")) {
            return 9000;
        } else if (plazas.equals("2 plazas")) {
            return 12000;
        } else {
            return 15000;
        }
    }
}
