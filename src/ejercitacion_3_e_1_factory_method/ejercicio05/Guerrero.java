package ejercitacion_3_e_1_factory_method.ejercicio05;

public class Guerrero implements Personaje {
    private final int vida = 150;
    private final int ataque = 25;
    private final int defensa = 20;
    private String arma;

    @Override
    public void equiparArmaInicial() {
        this.arma = "Espada Bastarda y Escudo de Hierro";
    }

    @Override
    public void mostrarFicha() {
        System.out.printf("GUERRERO | Vida: %d | Ataque: %d | Defensa: %d | Equipo: %s%n",
                vida, ataque, defensa, arma);
    }
}