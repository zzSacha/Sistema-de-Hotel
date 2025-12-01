package Proyecto_1;

public class Habitacion {
    private int numero;
    private int capacidad;
    private double precio;
    private String tipo;
    private String estado;          // Limpia, Ocupada, Sucia
    private String estadoRegistro;  // Activado, Desactivado

    public Habitacion(int numero, int capacidad, double precio, String tipo) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.precio = precio;
        this.tipo = tipo;
        this.estado = "Limpia";
        this.estadoRegistro = "Activado";
    }

    public int getNumero() { return numero; }
    public int getCapacidad() { return capacidad; }
    public double getPrecio() { return precio; }
    public String getTipo() { return tipo; }
    public String getEstado() { return estado; }
    public String getEstadoRegistro() { return estadoRegistro; }

    public void setEstado(String estado) { this.estado = estado; }

    public void setEstadoRegistro(String estadoRegistro) {
        if (!"Activado".equalsIgnoreCase(estadoRegistro) &&
            !"Desactivado".equalsIgnoreCase(estadoRegistro)) {
            throw new IllegalArgumentException("Estado de registro inválido");
        }
        this.estadoRegistro = estadoRegistro;
    }

    public void setCapacidad(int capacidad) {
        if (capacidad <= 0) throw new IllegalArgumentException("Capacidad inválida");
        this.capacidad = capacidad;
    }

    public void setPrecio(double precio) {
        if (precio <= 0) throw new IllegalArgumentException("Precio inválido");
        this.precio = precio;
    }

    public void setTipo(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) throw new IllegalArgumentException("Tipo inválido");
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Habitación " + numero +
               " | Tipo: " + tipo +
               " | Capacidad: " + capacidad +
               " | Precio: S/" + precio +
               " | Limpieza: " + estado +
               " | Registro: " + estadoRegistro;
    }
}
