package Proyecto_1;

public class Servicio {

    private String nombre;
    private double precio;
    private String estadoRegistro; // Activado / Desactivado

    public Servicio(String nombre, double precio) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre de servicio inválido");
        }
        if (precio <= 0) {
            throw new IllegalArgumentException("Precio inválido");
        }
        this.nombre = nombre;
        this.precio = precio;
        this.estadoRegistro = "Activado";
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getEstadoRegistro() {
        return estadoRegistro;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre de servicio inválido");
        }
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("Precio inválido");
        }
        this.precio = precio;
    }

    public void setEstadoRegistro(String estadoRegistro) {
        if (!"Activado".equalsIgnoreCase(estadoRegistro)
                && !"Desactivado".equalsIgnoreCase(estadoRegistro)) {
            throw new IllegalArgumentException("Estado de servicio inválido");
        }
        this.estadoRegistro = estadoRegistro;
    }

    @Override
    public String toString() {
        return nombre + " - S/ " + precio + " (" + estadoRegistro + ")";
    }
}
