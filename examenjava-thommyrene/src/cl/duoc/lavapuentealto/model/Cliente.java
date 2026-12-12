package cl.duoc.lavapuentealto.model;

public class Cliente {
    private String rut;
    private String nombreCompleto;
    private String telefono;

    public Cliente() {
    }

    public Cliente(String rut, String nombreCompleto, String telefono) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isBlank()) {
            throw new IllegalArgumentException("Ingrese el RUT.");
        }
        if (rut.trim().length() > 12) {
            throw new IllegalArgumentException("Use hasta 12 caracteres para el RUT.");
        }
        this.rut = rut.trim();
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.isBlank()) {
            throw new IllegalArgumentException("Ingrese el nombre completo.");
        }
        if (nombreCompleto.trim().length() > 100) {
            throw new IllegalArgumentException("Use hasta 100 caracteres para el nombre completo.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("Ingrese el teléfono.");
        }
        if (telefono.trim().length() > 15) {
            throw new IllegalArgumentException("Use hasta 15 caracteres para el teléfono.");
        }
        this.telefono = telefono.trim();
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "rut=" + rut +
                ", nombreCompleto=" + nombreCompleto +
                ", telefono=" + telefono +
                '}';
    }
}
