package ejercitacion_3_e_1_factory_method.ejercicio10;

public final class ContextoFiscal {
    private final String pais;
    private final String identificacionTributaria;
    private final double importeNeto;

    public ContextoFiscal(String pais, String identificacionTributaria, double importeNeto) {
        if (pais == null || pais.isBlank()) {
            throw new IllegalArgumentException("El país emisor es obligatorio.");
        }
        if (identificacionTributaria == null || identificacionTributaria.isBlank()) {
            throw new IllegalArgumentException("La identificación tributaria (CUIT/RFC/NIF) es obligatoria.");
        }
        if (importeNeto <= 0) {
            throw new IllegalArgumentException("El importe neto debe ser mayor a cero.");
        }
        this.pais = pais.trim().toUpperCase();
        this.identificacionTributaria = identificacionTributaria.trim();
        this.importeNeto = importeNeto;
    }

    public String getPais() { return pais; }
    public String getIdentificacionTributaria() { return identificacionTributaria; }
    public double getImporteNeto() { return importeNeto; }
}