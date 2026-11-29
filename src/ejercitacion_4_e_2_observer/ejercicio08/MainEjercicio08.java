package ejercitacion_4_e_2_observer.ejercicio08;

public class MainEjercicio08 {
    public static void main(String[] args) {
        InventarioProducto item = new InventarioProducto("SKU-8890", 50);

        item.agregarOyente(new ModuloFacturacion());
        item.agregarOyente(new ModuloEstadisticasVentas());

        System.out.println("--- Descontando 5 unidades por venta ---");
        item.modificarStock(-5);
    }
}