package Proyecto_1;

import java.util.ArrayList;

public class Estadia implements Facturable {

    private Huesped huesped;
    private Habitacion habitacion;
    private Reserva reserva;
    private ArrayList<Consumo> consumos;

    public Estadia(Huesped huesped, Habitacion habitacion, Reserva reserva) {
        this.huesped = huesped;
        this.habitacion = habitacion;
        this.reserva = reserva;
        this.consumos = new ArrayList<>();
    }

    public Huesped getHuesped() { return huesped; }
    public Habitacion getHabitacion() { return habitacion; }
    public Reserva getReserva() { return reserva; }
    public ArrayList<Consumo> getConsumos() { return consumos; }

    public void agregarConsumo(Servicio servicio, int cantidad) {
        if (servicio == null) throw new IllegalArgumentException("Servicio nulo");
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad inválida");
        consumos.add(new Consumo(servicio, cantidad));
    }

    @Override
    public double calcularTotal() {
        double total = reserva.calcularTotal();
        for (Consumo c : consumos) {
            total += c.getServicio().getPrecio() * c.getCantidad();
        }
        return total;
    }
}
