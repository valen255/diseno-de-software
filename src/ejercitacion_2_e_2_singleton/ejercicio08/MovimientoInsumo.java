package ejercitacion_2_e_2_singleton.ejercicio08;

import java.time.LocalDate;

public class MovimientoInsumo {
    private final String codigoInsumo;
    private final TipoMovimiento tipo;
    private final int cantidad;
    private final String sector;
    private final LocalDate fecha;

    public MovimientoInsumo(String codigoInsumo, TipoMovimiento tipo, int cantidad, String sector, LocalDate fecha) {
        this.codigoInsumo = codigoInsumo;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.sector = sector;
        this.fecha = fecha;
    }

    public String getCodigoInsumo() {
        return codigoInsumo;
    }

    public TipoMovimiento getTipo() {
        return tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getSector() {
        return sector;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Insumo: %s | Cant: %d | Sector: %s",
                fecha, tipo, codigoInsumo, cantidad, sector);
    }
}