package momento3;

import java.util.Random;

public class Personaje {
    private String nombre;
    private int puntosDeVida;
    private Arma[] arma;                       // cada personaje tiene varias armas
    private static final Random rand = new Random();

    private static final int PROB_HEADSHOT = 15; // 15% de probabilidad
    private static final int PROB_FALLO = 10;    // 10% de probabilidad

    public Personaje(String nombre, Arma[] arma) {
        this.nombre = nombre;
        this.arma = arma;
        this.puntosDeVida = 150; // vida inicial
    }

    // Ataca a otro personaje usando un arma al azar
    public void atacar(Personaje oponente) {
        Arma armaUsada = arma[rand.nextInt(arma.length)];

        // El disparo puede fallar
        if (rand.nextInt(100) < PROB_FALLO) {
            System.out.println(nombre + " dispara su " + armaUsada.getNombre() + " pero FALLA el tiro.");
            return;
        }

        int dano;
        String tipo;
        if (rand.nextInt(100) < PROB_HEADSHOT) {
            dano = armaUsada.getDanoCabeza();
            tipo = "HEADSHOT";
        } else {
            dano = armaUsada.getDano();
            tipo = "disparo al cuerpo";
        }

        oponente.recibirDano(dano);
        System.out.println(nombre + " ataca a " + oponente.getNombre() + " con " + armaUsada.getNombre()
                + " (" + tipo + ") causando " + dano + " puntos de dano.");
    }

    public void recibirDano(int dano) {
        this.puntosDeVida -= dano;
        if (this.puntosDeVida < 0) {
            this.puntosDeVida = 0;
        }
    }

    public boolean estaVivo() {
        return this.puntosDeVida > 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntosDeVida() {
        return puntosDeVida;
    }
}