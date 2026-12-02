package Valorant;
import java.util.Scanner;

public class Main {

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

    private static int elegirPersonaje(Scanner scanner, int numeroJugador) {
        System.out.println("Jugador " + numeroJugador + ", elige tu agente:\n");
        System.out.println("1. Jett");
        System.out.println("2. Phoenix");
        System.out.println("3. Sage");

        System.out.print("\nOpcion: ");
        int opcion = scanner.nextInt();
        while (opcion < 1 || opcion > 3) {
            System.out.print("Opcion invalida, elige 1, 2 o 3: ");
            opcion = scanner.nextInt();
        }
        System.out.println();
        return opcion;
    }

    private static Arma elegirArma(Scanner scanner, Personaje p) {
        Arma[] armas = Armeria.getArmas();
        System.out.println(p.getNombre() + ", elige tu arma (te la quedas toda la partida):");
        Armeria.mostrarArmas();
        System.out.print("\nOpcion: ");
        int opcion = scanner.nextInt();
        while (opcion < 1 || opcion > armas.length) {
            System.out.print("Opcion invalida, elige entre 1 y " + armas.length + ": ");
            opcion = scanner.nextInt();
        }
        System.out.println();
        return armas[opcion - 1];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== VALORANT UCC ===\n");

        Personaje p1 = crearPersonaje(elegirPersonaje(scanner, 1));
        p1.setArma(elegirArma(scanner, p1));

        Personaje p2 = crearPersonaje(elegirPersonaje(scanner, 2));
        p2.setArma(elegirArma(scanner, p2));

        JuegoLucha juego = new JuegoLucha(p1, p2);
        juego.iniciarPelea();
    }
}