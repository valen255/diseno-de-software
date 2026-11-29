package ejercitacion_4_e_2_observer.ejercicio01;

public class LoggerInteracciones implements ClickObserver {
    @Override
    public void onClick(String nombreBoton) {
        System.out.println("[Registro UI] Clic capturado en botón '" + nombreBoton + "'");
    }
}