package ejercitacion_3_e_1_factory_method.ejercicio05;

public class Mago implements Personaje {
    private final int vida = 80;
    private final int ataque = 40;
    private final int defensa = 8;
    private String arma;

    @Override
    public void equiparArmaInicial() {
        this.arma = "Báculo de Cristal Arcano";
    }

    @Override
    public void mostrarFicha() {
        System.out.printf("MAGO     | Vida: %d | Ataque: %d | Defensa: %d | Equipo: %s%n",
                vida, ataque, defensa, arma);
    }
}