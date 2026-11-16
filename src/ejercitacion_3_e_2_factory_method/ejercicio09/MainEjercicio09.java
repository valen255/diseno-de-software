package ejercitacion_3_e_2_factory_method.ejercicio09;

public class MainEjercicio09 {
    public static void main(String[] args) {
        SensorHardware temp = FactoriaSensoresHardware.inicializarSensor("MODBUS", 12, 9600);
        System.out.println("Lectura ModBus: " + temp.leerValor() + " °C");

        SensorHardware humedad = FactoriaSensoresHardware.inicializarSensor("I2C", 0x40, 400000);
        System.out.println("Lectura I2C: " + humedad.leerValor() + " %");

        FactoriaSensoresHardware.mostrarEstadoOperativo();
    }
}