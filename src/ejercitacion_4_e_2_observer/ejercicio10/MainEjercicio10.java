package ejercitacion_4_e_2_observer.ejercicio10;

import java.util.List;

public class MainEjercicio10 {
    public static void main(String[] args) {
        CuentaCorporativa cuenta = new CuentaCorporativa("CORP-90012", "MODERADO");

        cuenta.registrarEntidadRegulatoria(new PrevencionLavadoDinero());
        cuenta.registrarEntidadRegulatoria(new AnalisisLegalCorporativo());
        cuenta.registrarEntidadRegulatoria(new OrganismoRegulatorioInternacional());

        List<String> logInmutable = cuenta.alterarPerfilRiesgo("CRÍTICO");

        System.out.println("\n--- Registro Inmutable de Auditoría ---");
        for (String entrada : logInmutable) {
            System.out.println(" * " + entrada);
        }
    }
}