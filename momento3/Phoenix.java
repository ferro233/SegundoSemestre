package momento3;
 
public class Phoenix extends Personaje {

    public Phoenix() {
        super("Phoenix", new Arma[] {
            new Arma("Classic", 26, 78),
            new Arma("Vandal", 40, 160)
        });
    }

    @Override
    public void atacar(Personaje oponente) {
        System.out.println("Phoenix: Esto se pone caliente!");
        super.atacar(oponente);
    }
}
