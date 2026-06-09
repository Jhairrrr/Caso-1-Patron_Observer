package ConcreteObserver;

import Observer.Observador;

public class MarketingObserver implements Observador {
    @Override
    public void actualizar(String producto, double precioAnterior, double precioNuevo) {
        if (precioNuevo<precioAnterior){
            double porcentaje=((precioAnterior - precioNuevo)/precioAnterior)*100;

            if (porcentaje > 20){
                System.out.println("***OFERTA FLAS : producto "
                +producto +" bajo un "
                +String.format("%.2f", porcentaje)+"%");
            }
        }
    }
}
