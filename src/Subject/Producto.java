package Subject;

import Observer.Observador;

import java.util.ArrayList;
import java.util.List;

public class Producto  {
    private String nombre;
    private double precio;
    private List<Observador> observadores;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.observadores= new ArrayList<>();
    }

    public void registrarObservaor(Observador o){
        observadores.add(o);
    }
    public void eliminarObservador(Observador o){
        observadores.remove(o);
    }
    public void setPrecio(double nuevoPrecio){
        double precioAnterior = this.precio;
        this.precio = nuevoPrecio;
        notificarObservadores(precioAnterior, nuevoPrecio);
    }
    private void notificarObservadores(double antterior, double nuevo){
        for (Observador o: observadores){
            o.actualizar(nombre, antterior, nuevo);
        }
    }
}
