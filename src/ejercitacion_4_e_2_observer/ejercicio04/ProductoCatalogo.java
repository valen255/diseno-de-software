package ejercitacion_4_e_2_observer.ejercicio04;

import java.util.ArrayList;
import java.util.List;

public class ProductoCatalogo {
    private String nombre;
    private double precioActual;
    private List<PrecioObserver> interesados = new ArrayList<>();

    public ProductoCatalogo(String nombre, double precioInicial) {
        this.nombre = nombre;
        this.precioActual = precioInicial;
    }

    public void agregarInteresado(PrecioObserver obs) { interesados.add(obs); }
    public void removerInteresado(PrecioObserver obs) { interesados.remove(obs); }

    public void actualizarPrecio(double nuevoPrecio) {
        System.out.println("\n[Catálogo] Actualizando precio de '" + nombre + "' a $" + nuevoPrecio);
        if (nuevoPrecio < this.precioActual) {
            double rebaja = ((this.precioActual - nuevoPrecio) / this.precioActual) * 100;
            double anterior = this.precioActual;
            this.precioActual = nuevoPrecio;
            notificarRebaja(anterior, nuevoPrecio, rebaja);
        } else {
            this.precioActual = nuevoPrecio;
            System.out.println("[Catálogo] El precio subió o se mantuvo; no se envían alertas de descuento.");
        }
    }

    private void notificarRebaja(double anterior, double nuevo, double rebaja) {
        for (PrecioObserver obs : interesados) {
            obs.onBajadaPrecio(nombre, anterior, nuevo, rebaja);
        }
    }
}