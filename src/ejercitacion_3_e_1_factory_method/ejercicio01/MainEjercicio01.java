package ejercitacion_3_e_1_factory_method.ejercicio01;

public class MainEjercicio01 {
    public static void main(String[] args) {
        CreadorDocumento creadorTxt = new CreadorTextoPlano();
        creadorTxt.procesarNuevoDocumento("Apuntes de Diseño de Software");

        System.out.println("---");

        CreadorDocumento creadorRtf = new CreadorEnriquecido();
        creadorRtf.procesarNuevoDocumento("Informe Ejecutivo Anual");
    }
}