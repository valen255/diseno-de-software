package ejercitacion_3_e_2_factory_method.ejercicio06;

public class MainEjercicio06 {
    public static void main(String[] args) {
        LogisticaEnvioFactory correo = new FactoryCorreoTradicional();
        System.out.println(correo.cotizarOrden("Córdoba", 4.5, 650));

        LogisticaEnvioFactory expreso = new FactoryEnvioExpreso();
        System.out.println(expreso.cotizarOrden("Buenos Aires", 2.0, 1050));

        LogisticaEnvioFactory sucursal = new FactoryRetiroSucursal();
        System.out.println(sucursal.cotizarOrden("Mendoza", 1.2, 0));
    }
}