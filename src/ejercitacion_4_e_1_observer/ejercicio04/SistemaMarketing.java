package ejercitacion_4_e_1_observer.ejercicio04;

public class SistemaMarketing implements StockObserver {
    @Override
    public void alertaStockBajo(String nombreProducto, int stockActual, int umbral) {
        System.out.println("[MARKETING] 📢 Atención: Quedan pocas unidades de '" + nombreProducto + "'. Preparando campaña...");
    }
}