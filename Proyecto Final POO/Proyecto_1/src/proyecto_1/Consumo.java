package Proyecto_1;


public class Consumo{
private Servicio servicio;
private int Cantidad;

    public Consumo(Servicio servicio, int Cantidad) {
        this.servicio = servicio;
        this.Cantidad = Cantidad;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public int getCantidad() {
        return Cantidad;
    }
public double calcularTotal(){
    return servicio.getPrecio()*Cantidad;
}
    
}
