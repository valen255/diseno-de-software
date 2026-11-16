package ejercitacion_3_e_2_factory_method.ejercicio10;

public final class SolicitudNotarial {
    private final String jurisdiccion;
    private final String titular;
    private final String identificadorCatastral;

    public SolicitudNotarial(String jurisdiccion, String titular, String identificadorCatastral) {
        if (jurisdiccion == null || jurisdiccion.isBlank()) {
            throw new IllegalArgumentException("La jurisdicción registral es obligatoria.");
        }
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("El nombre del titular es obligatorio.");
        }
        if (identificadorCatastral == null || identificadorCatastral.isBlank()) {
            throw new IllegalArgumentException("La matrícula o identificador catastral es obligatorio.");
        }
        this.jurisdiccion = jurisdiccion.trim().toUpperCase();
        this.titular = titular.trim();
        this.identificadorCatastral = identificadorCatastral.trim();
    }

    public String getJurisdiccion() { return jurisdiccion; }
    public String getTitular() { return titular; }
    public String getIdentificadorCatastral() { return identificadorCatastral; }
}