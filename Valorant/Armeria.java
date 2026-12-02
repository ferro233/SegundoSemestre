package Valorant;

public class Armeria {
    private static final Arma[] ARMAS = {
        new Arma("Classic", 26, 78),
        new Arma("Sheriff", 55, 159),
        new Arma("Phantom", 39, 156),
        new Arma("Vandal", 40, 160)
    };

    public static Arma[] getArmas() {
        return ARMAS;
    }

    public static void mostrarArmas() {
        for (int i = 0; i < ARMAS.length; i++) {
            System.out.println("     " + (i + 1) + ". " + ARMAS[i].getNombre() + ": "
                    + ARMAS[i].getDano() + " de dano al cuerpo / "
                    + ARMAS[i].getDanoCabeza() + " a la cabeza");
        }
    }
}
