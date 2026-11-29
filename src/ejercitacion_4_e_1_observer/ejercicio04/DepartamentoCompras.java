package ejercitacion_4_e_1_observer.ejercicio04;

public class DepartamentoCompras implements StockObserver {
    @Override
    public void alertaStockBajo(String nombreProducto, int stockActual, int umbral) {
        System.out.println("[DEPTO. COMPRAS] 🛒 Alerta: '" + nombreProducto + "' bajó a " + stockActual + " unidades. Generando orden de reabastecimiento...");
    }
}