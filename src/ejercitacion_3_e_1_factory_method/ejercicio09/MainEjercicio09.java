package ejercitacion_3_e_1_factory_method.ejercicio09;

public class MainEjercicio09 {
    public static void main(String[] args) {
        ConectorIoT sensorTemp = FactoriaIoT.obtenerCanalOperativo("MQTT", "tcp://broker.planta:8883", "TOKEN_SEGURO_99");
        sensorTemp.enviarTelemetria("{\"temp\": 24.7}");

        ConectorIoT gateway = FactoriaIoT.obtenerCanalOperativo("HTTP", "https://api.planta.io/v1", "TOKEN_HTTPS_11");
        gateway.enviarTelemetria("{\"presion\": 1013}");

        FactoriaIoT.imprimirMetricasEstado();
    }
}