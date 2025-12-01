package Proyecto_1;

public class AutoServicio {

    private HotelSystem hotel;

    public AutoServicio(HotelSystem hotel) {
        this.hotel = hotel;
    }

    public boolean registrarHuesped(String dni, String nombre, String apellido, String telefono) {
        for (Huesped h : hotel.getHuespedes()) {
            if (h.getDni().equals(dni)) return false;
        }
        Huesped nuevo = new Huesped(dni, nombre, apellido, telefono);
        hotel.getHuespedes().add(nuevo);
        return true;
    }

    private Huesped buscarHuesped(String dni) {
        for (Huesped h : hotel.getHuespedes()) {
            if (h.getDni().equals(dni)) return h;
        }
        return null;
    }

    public Reserva crearReserva(String dni, String fechaIngreso,
                                String fechaSalida, Habitacion habitacion) {
        Huesped h = buscarHuesped(dni);
        if (h == null || habitacion == null) return null;

        Reserva r = new Reserva(h, fechaIngreso, fechaSalida, habitacion.getTipo());
        r.setHabitacionAsignada(habitacion);
        hotel.getReservas().add(r);
        return r;
    }

    public boolean validarReserva(Reserva reserva) {
        if (reserva == null) return false;
        if (reserva.getHabitacionAsignada() == null) return false;
        return hotel.getReservas().contains(reserva);
    }

    public Estadia checkInAutomatico(Reserva reserva) {
        if (!validarReserva(reserva)) return null;
        Habitacion h = reserva.getHabitacionAsignada();
        Estadia e = new Estadia(reserva.getHuesped(), h, reserva);
        h.setEstado("Ocupada");
        hotel.getEstadias().add(e);
        // eliminar de reservas pendientes
        hotel.getReservas().remove(reserva);
        return e;
    }

    // Para buscar la estadía con un código de reserva
    public Estadia buscarEstadiaPorCodigo(int codigoReserva) {
        for (Estadia e : hotel.getEstadias()) {
            if (e.getReserva() != null && e.getReserva().getCodigo() == codigoReserva) {
                return e;
            }
        }
        return null;
    }

    public boolean registrarConsumo(Estadia estadia, Servicio servicio, int cantidad) {
        if (estadia == null || servicio == null || cantidad <= 0) return false;
        if (!"Activado".equalsIgnoreCase(servicio.getEstadoRegistro())) return false;
        estadia.agregarConsumo(servicio, cantidad);
        return true;
    }

    public double checkOutAutomatico(Estadia estadia) {
        if (estadia == null) return 0.0;
        double total = estadia.calcularTotal();
        estadia.getHabitacion().setEstado("Sucia");
        hotel.getEstadias().remove(estadia);
        return total;
    }
}
