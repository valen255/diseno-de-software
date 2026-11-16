package ejercitacion_3_e_1_factory_method.ejercicio06;

public class MainEjercicio06 {
    public static void main(String[] args) {
        ProcesadorPagoFactory cobroTarjeta = new FactoryTarjetaCredito();
        System.out.println(cobroTarjeta.ejecutarCobro(12000.0));

        ProcesadorPagoFactory cobroTransferencia = new FactoryTransferencia();
        System.out.println(cobroTransferencia.ejecutarCobro(25000.0));

        ProcesadorPagoFactory cobroWallet = new FactoryMonederoDigital();
        System.out.println(cobroWallet.ejecutarCobro(850.0));
    }
}