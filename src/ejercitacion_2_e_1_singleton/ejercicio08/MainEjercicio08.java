package ejercitacion_2_e_1_singleton.ejercicio08;

public class MainEjercicio08 {
    public static void main(String[] args) {
        // En la aplicación real inyectamos la instancia única
        ServicioPago pasarela = PasarelaPagoUnica.getInstance();
        ProcesadorPedidos procesador = new ProcesadorPedidos(pasarela);
        procesador.confirmarCompra("CTA-9981", 15400.50);

        // En un test unitario podríamos inyectar fácilmente un doble de prueba sin tocar el Singleton:
        ProcesadorPedidos procesadorTest = new ProcesadorPedidos((cuenta, monto) -> true);
        procesadorTest.confirmarCompra("CTA-TEST", 100.0);
    }
}