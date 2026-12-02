package momento3;
import java.util.Scanner;

public class Main {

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
    