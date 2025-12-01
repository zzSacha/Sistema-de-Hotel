package Proyecto_1;

public class Recepcionista extends Empleado {

    private HotelSystem hotel;

    public Recepcionista(String dni, String nombre, String apellido,
                         String usuario, String password, HotelSystem hotel) {
        super(dni, nombre, apellido, usuario, password);
        this.hotel = hotel;
    }

    //  Huéspedes
    public void registrarHuesped(Huesped h) {
        hotel.getHuespedes().add(h);
    }

    public Huesped buscarHuesped(String dni) {
        for (Huesped h : hotel.getHuespedes()) {
            if (h.getDni().equals(dni)) return h;
        }
        return null;
    }

    //  Reservas 
    public Reserva crearReserva(Huesped huesped, String fechaIngreso,
                                String fechaSalida, Habitacion habitacion) {
        if (huesped == null) throw new IllegalArgumentException("Huésped nulo");
        if (habitacion == null) throw new IllegalArgumentException("Habitación nula");

        Reserva r = new Reserva(huesped, fechaIngreso, fechaSalida, habitacion.getTipo());
        r.setHabitacionAsignada(habitacion);
        hotel.getReservas().add(r);
        return r;
    }

    public Reserva buscarReservaPorCodigo(int codigo) {
        for (Reserva r : hotel.getReservas()) {
            if (r.getCodigo() == codigo) return r;
        }
        return null;
    }

    // Arreglo bug: también actualiza tipoHabitacion
    public void modificarReservaHabitacion(Reserva reserva, Habitacion nuevaHabitacion) {
        if (reserva == null || nuevaHabitacion == null) {
            throw new IllegalArgumentException("Reserva o habitación nula");
        }
        reserva.setHabitacionAsignada(nuevaHabitacion);
        reserva.setTipoHabitacion(nuevaHabitacion.getTipo());
    }

    // Estadías (Check-in / Check-out) 
    public Estadia checkIn(Reserva reserva) {
        if (reserva == null) throw new IllegalArgumentException("Reserva nula");
        Habitacion hab = reserva.getHabitacionAsignada();
        if (hab == null) throw new IllegalArgumentException("Reserva sin habitación asignada");
        Estadia e = new Estadia(reserva.getHuesped(), hab, reserva);
        hab.setEstado("Ocupada");
        hotel.getEstadias().add(e);
        // eliminar de reservas pendientes
        hotel.getReservas().remove(reserva);
        return e;
    }

    public double checkOut(Estadia e) {
        if (e == null) throw new IllegalArgumentException("Estadía nula");
        double total = e.calcularTotal();
        e.getHabitacion().setEstado("Sucia");
        hotel.getEstadias().remove(e);
        return total;
    }

    // Consumo 
    public void registrarConsumo(Estadia e, Servicio s, int cantidad) {
        if (e == null) throw new IllegalArgumentException("Estadía nula");
        if (s == null) throw new IllegalArgumentException("Servicio nulo");
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad inválida");
        if (!"Activado".equalsIgnoreCase(s.getEstadoRegistro())) {
            throw new IllegalArgumentException("Servicio desactivado");
        }
        e.agregarConsumo(s, cantidad);
    }

    // impieza 
    public void limpiarHabitacion(Habitacion h) {
        if (h == null) throw new IllegalArgumentException("Habitación nula");
        for (Empleado emp : hotel.getEmpleados()) {
            if (emp instanceof PersonalLimpieza) {
                ((PersonalLimpieza) emp).limpiarHabitacion(h);
                return;
            }
        }
        // fallback
        h.setEstado("Limpia");
    }
}
