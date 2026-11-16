package ejercitacion_3_e_2_factory_method.ejercicio10;

public class MainEjercicio10 {
    public static void main(String[] args) {
        RegistroNotarialFactory registroAR = new RegistroArgentinaFactory();
        SolicitudNotarial solAr = new SolicitudNotarial("AR", "Valentina Quiroga", "MAT-04-19842");
        TituloPropiedad tituloAr = registroAR.emitirTituloLegal(solAr);
        System.out.println(tituloAr.generarDocumentoOficial());

        RegistroNotarialFactory registroES = new RegistroEspanaFactory();
        SolicitudNotarial solEs = new SolicitudNotarial("ES", "Yamila Quiroga", "9872023VH5797S");
        TituloPropiedad tituloEs = registroES.emitirTituloLegal(solEs);
        System.out.println(tituloEs.generarDocumentoOficial());
    }
}