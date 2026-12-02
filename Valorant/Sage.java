package Valorant;
public class Sage extends Personaje {

    public Sage() {
        super("Sage");
    }

    @Override
    public void atacar(Personaje oponente) {
        System.out.println("Sage: Te voy a congelar!");
        super.atacar(oponente);
    }
}