package ejercitacion_4_e_1_observer.ejercicio04;

public class MainEjercicio04 {
    public static void main(String[] args) {
        Producto laptop = new Producto("Laptop Gamer", 10, 3);
        laptop.agregarObservador(new DepartamentoCompras());
        laptop.agregarObservador(new SistemaMarketing());

        System.out.println("--- Venta de 4 unidades ---");
        laptop.vender(4);

        System.out.println("\n--- Venta de 4 unidades más (Cruza umbral) ---");
        laptop.vender(4);
    }
}