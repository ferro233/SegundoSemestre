package Valorant;

public class Jett extends Personaje {

    public Jett() {
        super("Jett");
    }

    @Override
    public void atacar(Personaje oponente) {
        System.out.println("Jett: Ataco con la velocidad del viento!");
        super.atacar(oponente);
    }
}