package ejercitacion_2_e_2_singleton.ejercicio08;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class RegistroInsumos {
    private static RegistroInsumos instancia;
    private final List<MovimientoInsumo> movimientos;

    private RegistroInsumos() {
        this.movimientos = new ArrayList<>();
    }

    public static RegistroInsumos getInstance() {
        if (instancia == null) {
            instancia = new RegistroInsumos();
        }
        return instancia;
    }

    public void registrarMovimiento(String codigoInsumo, TipoMovimiento tipo, int cantidad, String sector, LocalDate fecha) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva.");
        }
        if (tipo == TipoMovimiento.SALIDA) {
            int saldoActual = calcularSaldo(codigoInsumo);
            if (cantidad > saldoActual) {
                throw new IllegalStateException("Saldo insuficiente para " + codigoInsumo + ". Disponible: " + saldoActual);
            }
        }
        movimientos.add(new MovimientoInsumo(codigoInsumo, tipo, cantidad, sector, fecha));
    }

    public int calcularSaldo(String codigoInsumo) {
        return movimientos.stream()
                .filter(m -> m.getCodigoInsumo().equalsIgnoreCase(codigoInsumo))
                .mapToInt(m -> m.getTipo() == TipoMovimiento.ENTRADA ? m.getCantidad() : -m.getCantidad())
                .sum();
    }

    public List<MovimientoInsumo> obtenerHistorialCompleto() {
        return Collections.unmodifiableList(movimientos);
    }

    public List<MovimientoInsumo> filtrar(String codigoInsumo, String sector) {
        return movimientos.stream()
                .filter(m -> m.getCodigoInsumo().equalsIgnoreCase(codigoInsumo) && m.getSector().equalsIgnoreCase(sector))
                .collect(Collectors.toUnmodifiableList());
    }
}