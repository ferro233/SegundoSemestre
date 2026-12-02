package Valorant;
public class JuegoLucha {
    private Personaje jugador1;
    private Personaje jugador2;
    private int numeroTurno = 1;

    public JuegoLucha(Personaje jugador1, Personaje jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
    }

    public void iniciarPelea() {
        System.out.println("==================================");
        System.out.println("   " + jugador1.getNombre() + " (" + jugador1.getArma().getNombre() + ")"
                + "  VS  "
                + jugador2.getNombre() + " (" + jugador2.getArma().getNombre() + ")");
        System.out.println("==================================");
        System.out.println("\nLa pelea comienza!\n");

        while (jugador1.estaVivo() && jugador2.estaVivo()) {
            turno(jugador1, jugador2);
            if (jugador2.estaVivo()) {
                turno(jugador2, jugador1);
            }
        }

        System.out.println("==================================");
        if (jugador1.estaVivo()) {
            System.out.println(jugador1.getNombre() + " ha ganado la pelea con "
                    + jugador1.getPuntosDeVida() + " puntos de vida.");
        } else {
            System.out.println(jugador2.getNombre() + " ha ganado la pelea con "
                    + jugador2.getPuntosDeVida() + " puntos de vida.");
        }
        System.out.println("==================================");
    }

    private void turno(Personaje atacante, Personaje defensor) {
        System.out.println("--- Turno " + numeroTurno++ + ": " + atacante.getNombre() + " ---");
        System.out.println("Vida de " + defensor.getNombre() + " antes: " + defensor.getPuntosDeVida());
        atacante.atacar(defensor);
        System.out.println("Vida de " + defensor.getNombre() + " despues: " + defensor.getPuntosDeVida() + "\n");
    }
}