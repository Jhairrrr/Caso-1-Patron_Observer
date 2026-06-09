package ConcreteObserver;

import Observer.Observador;

public class ClienteObserver implements Observador {

    private String nombreCliente;

    public ClienteObserver(String nombreCliente){
        this.nombreCliente = nombreCliente;
    }

    @Override
    public void actualizar(String producto, double precioAnterior, double precioNuevo) {
        System.out.println("Cliente" +nombreCliente +
                "-> El producto"+ producto +
                " Ahora cuesta "+ precioNuevo);
    }
}
