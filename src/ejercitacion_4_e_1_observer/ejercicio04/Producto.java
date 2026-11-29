package ejercitacion_4_e_1_observer.ejercicio04;

import java.util.ArrayList;
import java.util.List;

public class Producto {
    private String nombre;
    private int stock;
    private int umbralMinimo;
    private List<StockObserver> observadores = new ArrayList<>();

    public Producto(String nombre, int stockInicial, int umbralMinimo) {
        this.nombre = nombre;
        this.stock = stockInicial;
        this.umbralMinimo = umbralMinimo;
    }

    public void agregarObservador(StockObserver obs) { observadores.add(obs); }
    public void eliminarObservador(StockObserver obs) { observadores.remove(obs); }

    public void vender(int cantidad) {
        if (cantidad > stock) {
            System.out.println("[Venta] No hay suficiente stock de " + nombre);
            return;
        }
        stock -= cantidad;
        System.out.println("[Venta] Se vendieron " + cantidad + " unidades de " + nombre + ". Stock restante: " + stock);

        if (stock <= umbralMinimo) {
            notificarObservadores();
        }
    }

    private void notificarObservadores() {
        for (StockObserver obs : observadores) {
            obs.alertaStockBajo(nombre, stock, umbralMinimo);
        }
    }
}