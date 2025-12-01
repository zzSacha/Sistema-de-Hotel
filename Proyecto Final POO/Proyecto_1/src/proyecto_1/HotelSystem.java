package Proyecto_1;

import java.util.ArrayList;

public class HotelSystem {

    private ArrayList<Empleado> empleados;
    private ArrayList<Huesped> huespedes;
    private ArrayList<Habitacion> habitaciones;
    private ArrayList<Servicio> servicios;
    private ArrayList<Reserva> reservas;
    private ArrayList<Estadia> estadias;

    public HotelSystem() {
        empleados = new ArrayList<>();
        huespedes = new ArrayList<>();
        habitaciones = new ArrayList<>();
        servicios = new ArrayList<>();
        reservas = new ArrayList<>();
        estadias = new ArrayList<>();
    }

    public ArrayList<Empleado> getEmpleados() { return empleados; }
    public ArrayList<Huesped> getHuespedes() { return huespedes; }
    public ArrayList<Habitacion> getHabitaciones() { return habitaciones; }
    public ArrayList<Servicio> getServicios() { return servicios; }
    public ArrayList<Reserva> getReservas() { return reservas; }
    public ArrayList<Estadia> getEstadias() { return estadias; }

    public void agregarEmpleado(Empleado e) { empleados.add(e); }
    public void agregarHuesped(Huesped h) { huespedes.add(h); }
    public void agregarHabitacion(Habitacion h) { habitaciones.add(h); }
    public void agregarServicio(Servicio s) { servicios.add(s); }
    public void agregarReserva(Reserva r) { reservas.add(r); }
    public void agregarEstadia(Estadia e) { estadias.add(e); }
}