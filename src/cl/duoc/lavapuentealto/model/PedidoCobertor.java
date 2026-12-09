package cl.duoc.lavapuentealto.model;

import java.time.LocalDate;

public class PedidoCobertor extends Pedido {
    private final String plazas;
    private final String temporada;

    public PedidoCobertor(String codigo, Cliente cliente, LocalDate fechaIngreso,
                      String descripcion, int cantidadRopa, String plazas, String temporada) {
        super(codigo, "CB", cliente, fechaIngreso, descripcion, cantidadRopa);
        if (!"1 plaza".equals(plazas) && !"2 plazas".equals(plazas) && !"King".equals(plazas)) {
            throw new IllegalArgumentException("Seleccione 1 plaza, 2 plazas o King.");
        }
        if (!"verano".equals(temporada) && !"invierno".equals(temporada) && !"todo el año".equals(temporada)) {
            throw new IllegalArgumentException("Seleccione verano, invierno o todo el año.");
        }
        this.plazas = plazas;
        this.temporada = temporada;
    }

    public String getPlazas() {
        return plazas;
    }

    public String getTemporada() {
        return temporada;
    }

    @Override
    public double calcularCosto() {
        return switch (plazas) {
            case "1 plaza" -> 9000;
            case "2 plazas" -> 12000;
            case "King" -> 15000;
            default -> throw new IllegalStateException("Plazas de cobertor desconocidas.");
        };
    }
}
