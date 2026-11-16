package ejercitacion_3_e_2_factory_method.ejercicio04;

public abstract class SistemaFacturacion {
    public abstract GeneradorComprobante crearGenerador();

    public void procesarComprobante(String cliente, double importe) {
        if (cliente == null || cliente.isBlank()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        if (importe <= 0) {
            throw new IllegalArgumentException("El importe monetario debe ser mayor a cero.");
        }
        GeneradorComprobante generador = crearGenerador();
        generador.emitir(cliente, importe);
    }
}