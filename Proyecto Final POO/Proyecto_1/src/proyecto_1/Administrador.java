package Proyecto_1;

public class Administrador extends Empleado {

    private HotelSystem hotel;

    public Administrador(String dni, String nombre, String apellido,
                         String usuario, String password, HotelSystem hotel) {
        super(dni, nombre, apellido, usuario, password);
        this.hotel = hotel;
    }

    // EMPLEADOS
    public void registrarEmpleado(Empleado e) {
        hotel.getEmpleados().add(e);
    }

    public void registrarPersonalLimpieza(PersonalLimpieza p) {
        hotel.getEmpleados().add(p);
    }

    public Empleado buscarEmpleado(String dni) {
        for (Empleado e : hotel.getEmpleados()) {
            if (e.getDni().equals(dni)) return e;
        }
        return null;
    }

    public boolean desactivarEmpleado(String dni) {
        Empleado e = buscarEmpleado(dni);
        if (e != null && "Activado".equalsIgnoreCase(e.getEstado())) {
            e.setEstado("Desactivado");
            return true;
        }
        return false;
    }

    public boolean activarEmpleado(String dni) {
        Empleado e = buscarEmpleado(dni);
        if (e != null && "Desactivado".equalsIgnoreCase(e.getEstado())) {
            e.setEstado("Activado");
            return true;
        }
        return false;
    }

    // HABITACIONES
    public void registrarHabitacion(Habitacion h) {
        hotel.getHabitaciones().add(h);
    }

    public Habitacion buscarHabitacion(int numero) {
        for (Habitacion h : hotel.getHabitaciones()) {
            if (h.getNumero() == numero) return h;
        }
        return null;
    }

    public boolean desactivarHabitacion(int numero) {
        Habitacion h = buscarHabitacion(numero);
        if (h != null && "Activado".equalsIgnoreCase(h.getEstadoRegistro())) {
            h.setEstadoRegistro("Desactivado");
            return true;
        }
        return false;
    }

    public boolean activarHabitacion(int numero) {
        Habitacion h = buscarHabitacion(numero);
        if (h != null && "Desactivado".equalsIgnoreCase(h.getEstadoRegistro())) {
            h.setEstadoRegistro("Activado");
            return true;
        }
        return false;
    }

    public boolean modificarHabitacion(int numero, int nuevaCapacidad,
                                       double nuevoPrecio, String nuevoTipo) {
        Habitacion h = buscarHabitacion(numero);
        if (h == null) return false;
        h.setCapacidad(nuevaCapacidad);
        h.setPrecio(nuevoPrecio);
        h.setTipo(nuevoTipo);
        return true;
    }

    //SERVICIOS
    public void registrarServicio(Servicio s) {
        hotel.getServicios().add(s);
    }

    public Servicio buscarServicio(String nombre) {
        for (Servicio s : hotel.getServicios()) {
            if (s.getNombre().equalsIgnoreCase(nombre)) return s;
        }
        return null;
    }

    // Desactivar 
    public boolean desactivarServicio(String nombre) {
        Servicio s = buscarServicio(nombre);
        if (s != null && "Activado".equalsIgnoreCase(s.getEstadoRegistro())) {
            s.setEstadoRegistro("Desactivado");
            return true;
        }
        return false;
    }

    public boolean activarServicio(String nombre) {
        Servicio s = buscarServicio(nombre);
        if (s != null && "Desactivado".equalsIgnoreCase(s.getEstadoRegistro())) {
            s.setEstadoRegistro("Activado");
            return true;
        }
        return false;
    }

    // Si igual quieres eliminar del sistema
    public boolean eliminarServicio(String nombre) {
        return hotel.getServicios().removeIf(s -> s.getNombre().equalsIgnoreCase(nombre));
    }
}
