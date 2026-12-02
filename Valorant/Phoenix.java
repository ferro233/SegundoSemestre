package Valorant;

 public class Phoenix extends Personaje {

    public Phoenix() {
        super("Phoenix");
    }

    @Override
    public void atacar(Personaje oponente) {
        System.out.println("Phoenix: Esto se pone caliente!");
        super.atacar(oponente);
    }
}
