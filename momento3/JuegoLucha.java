package momento3;
import java.util.Scanner;

public class JuegoLucha {
    private Personaje jugador1;
    private Personaje jugador2;

    public JuegoLucha(Personaje jugador1, Personaje jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
    }

    public void iniciarPelea() {
        System.out.println("\nLa pelea comienza entre " + jugador1.getNombre()
                + " y " + jugador2.getNombre() + "...\n");

        while (jugador1.estaVivo() && jugador2.estaVivo()) {
            turno(jugador1, jugador2);
            if (jugador2.estaVivo()) {
                turno(jugador2, jugador1);
            }
        }

        if (jugador1.estaVivo()) {
            System.out.println(jugador1.getNombre() + " ha ganado la pelea.");
        } else {
            System.out.println(jugador2.getNombre() + " ha ganado la pelea.");
        }
    }

    private void turno(Personaje atacante, Personaje defensor) {
        System.out.println("Turno de " + atacante.getNombre() + ". Puntos de vida de "
                + defensor.getNombre() + ": " + defensor.getPuntosDeVida());
        atacante.atacar(defensor);
        System.out.println(defensor.getNombre() + " ahora tiene "
                + defensor.getPuntosDeVida() + " puntos de vida.\n");
    }

    // Crea el personaje segun la opcion elegida
    private static Personaje crearPersonaje(int opcion) {
        switch (opcion) {
            case 1:
                return new Jett();
            case 2:
                return new Phoenix();
            default:
                return new Sage();
        }
    }

    private static int elegir(Scanner scanner, int numeroJugador) {
        System.out.println("Jugador " + numeroJugador + ", elige tu agente:");
        System.out.println("1. Jett (Classic + Phantom)");
        System.out.println("2. Phoenix (Classic + Vandal)");
        System.out.println("3. Sage (Classic + Sheriff)");
        System.out.print("Opcion: ");
        int opcion = scanner.nextInt();
        while (opcion < 1 || opcion > 3) {
            System.out.print("Opcion invalida, elige 1, 2 o 3: ");
            opcion = scanner.nextInt();
        }
        return opcion;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== VALORANT UCC ===\n");
        Personaje p1 = crearPersonaje(elegir(scanner, 1));
        Personaje p2 = crearPersonaje(elegir(scanner, 2));

        JuegoLucha juego = new JuegoLucha(p1, p2);
        juego.iniciarPelea();
    }
}