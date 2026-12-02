package momento3;

public class Jett extends Personaje {

    public Jett() {
        super("Jett", new Arma[] {
            new Arma("Classic", 26, 78),
            new Arma("Phantom", 39, 156)
        });
    }

    @Override
    public void atacar(Personaje oponente) {
        System.out.println("Jett: Ataco con la velocidad del viento!");
        super.atacar(oponente);
    }
}
