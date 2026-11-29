package ejercitacion_4_e_1_observer.ejercicio04;

public interface StockObserver {
    void alertaStockBajo(String nombreProducto, int stockActual, int umbral);
}