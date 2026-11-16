package ejercitacion_3_e_1_factory_method.ejercicio08;

public class MainEjercicio08 {
    public static void main(String[] args) {
        ServicioRespaldo backupWin = new ServicioRespaldo(new FactoriaZIP());
        backupWin.respaldarDirectorio("/usuarios/documentos/proyecto");

        ServicioRespaldo backupLinux = new ServicioRespaldo(new FactoriaGZ());
        backupLinux.respaldarDirectorio("/var/log/sistema.log");
    }
}