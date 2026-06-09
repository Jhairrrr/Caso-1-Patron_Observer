import ConcreteObserver.ClienteObserver;
import ConcreteObserver.HistorialObserver;
import ConcreteObserver.MarketingObserver;
import Subject.Producto;

public class Main {
    static void main(String[] args) {
        Producto laptop = new Producto("Laptop Gamer", 5000);

        laptop.registrarObservaor(new ClienteObserver("Juan"));
        laptop.registrarObservaor(new ClienteObserver("Cami"));
        laptop.registrarObservaor(new HistorialObserver());
        laptop.registrarObservaor(new MarketingObserver());

        System.out.println("===Cambio 1==");
        laptop.setPrecio(5200);

        System.out.println("\n=== Cambio 2===");
        System.out.println(4500);

        System.out.println("\n ===CAMBIO 3===");
        laptop.setPrecio(3000);
    }
}
