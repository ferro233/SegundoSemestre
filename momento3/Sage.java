package momento3;

public class Sage extends Personaje {

    public Sage() {
        super("Sage", new Arma[] {
            new Arma("Classic", 26, 78),
            new Arma("Sheriff", 55, 159)
        });
    }

    @Override
    public void atacar(Personaje oponente) {
        System.out.println("Sage: Te voy a congelar!");
        super.atacar(oponente);
    }
}
