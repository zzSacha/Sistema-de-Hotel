package Proyecto_1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Reserva implements Facturable {

    private static int contador = 1;
    private int codigo;
    private Huesped huesped;
    private String fechaIngreso; // "yyyy-MM-dd"
    private String fechaSalida;  // "yyyy-MM-dd"
    private String tipoHabitacion;
    private Habitacion habitacionAsignada;

    public Reserva(Huesped huesped, String fechaIngreso, String fechaSalida, String tipoHabitacion) {
        this.huesped = huesped;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
        this.tipoHabitacion = tipoHabitacion;
        this.codigo = contador++;
    }

    public int getCodigo() {
        return codigo;
    }

    public Huesped getHuesped() {
        return huesped;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public String getFechaSalida() {
        return fechaSalida;
    }

    public String getTipoHabitacion() {
        return tipoHabitacion;
    }

    public Habitacion getHabitacionAsignada() {
        return habitacionAsignada;
    }

    public void setHabitacionAsignada(Habitacion habitacionAsignada) {
        this.habitacionAsignada = habitacionAsignada;
    }

    // Para corregir el bug de cambiar habitación pero no el tipo
    public void setTipoHabitacion(String tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public int calcularNoches() {
        try {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate fi = LocalDate.parse(fechaIngreso, f);
            LocalDate fs = LocalDate.parse(fechaSalida, f);
            long dias = ChronoUnit.DAYS.between(fi, fs);
            return (int) (dias <= 0 ? 1 : dias);
        } catch (Exception e) {
            return 1;
        }
    }

    @Override
    public double calcularTotal() {
        if (habitacionAsignada == null) return 0.0;
        return habitacionAsignada.getPrecio() * calcularNoches();
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "codigo=" + codigo +
                ", huesped=" + (huesped != null ? huesped.getDni() : "null") +
                ", fi=" + fechaIngreso +
                ", fs=" + fechaSalida +
                ", tipo=" + tipoHabitacion +
                ", hab=" + (habitacionAsignada != null ? habitacionAsignada.getNumero() : "sin asignar") +
                '}';
    }
}
