package ejercitacion_4_e_2_observer.ejercicio08;

public class ModuloEstadisticasVentas implements InventarioObserver {
    @Override
    public void onStockActualizado(String sku, int stockActual) {
        System.out.println("[Estadísticas] Registrando movimiento de inventario en tablero BI para SKU " + sku);
    }
}