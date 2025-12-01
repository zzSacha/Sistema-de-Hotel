package Proyecto_1;

public class PersonalLimpieza extends Empleado {

    private HotelSystem hotel;

    public PersonalLimpieza(String dni, String nombre, String apellido,
                            String usuario, String password, HotelSystem hotel) {
        super(dni, nombre, apellido, usuario, password);
        this.hotel = hotel;
    }

    public void limpiarHabitacion(Habitacion habitacion) {
        if (habitacion == null) throw new IllegalArgumentException("Habitación nula");
        habitacion.setEstado("Limpia");
    }
}
