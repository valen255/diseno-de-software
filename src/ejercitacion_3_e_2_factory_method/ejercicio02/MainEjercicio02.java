package ejercitacion_3_e_2_factory_method.ejercicio02;

public class MainEjercicio02 {
    public static void main(String[] args) {
        String preferenciaUsuario = "NUBE";

        FactoriaRepositorio factoria = preferenciaUsuario.equalsIgnoreCase("LOCAL")
                ? new FactoriaAlmacenamientoLocal()
                : new FactoriaAlmacenamientoNube();

        factoria.respaldarMultimedia("presentacion.mp4", new byte[1024]);
    }
}