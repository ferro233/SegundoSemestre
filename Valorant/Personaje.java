package Valorant;

import java.util.Random;

public class Personaje {
    private String nombre;
    private int puntosDeVida;
    private Arma arma; // el arma que eligio, la conserva toda la partida
    private static final Random rand = new Random();

    private static final int PROB_HEADSHOT = 15; // 15% de probabilidad
    private static final int PROB_FALLO = 10;    // 10% de probabilidad

    public Personaje(String nombre) {
        this.nombre = nombre;
        this.puntosDeVida = 150;
    }

    public void setArma(Arma arma) {
        this.arma = arma;
    }

    public Arma getArma() {
        return arma;
    }

    // Ataca siempre con su arma
    public void atacar(Personaje oponente) {
        if (rand.nextInt(100) < PROB_FALLO) {
            System.out.println(nombre + " dispara su " + arma.getNombre() + " pero FALLA el tiro.");
            return;
        }

        int dano;
        String tipo;
        if (rand.nextInt(100) < PROB_HEADSHOT) {
            dano = arma.getDanoCabeza();
            tipo = "HEADSHOT";
        } else {
            dano = arma.getDano();
            tipo = "disparo al cuerpo";
        }

        oponente.recibirDano(dano);
        System.out.println(nombre + " ataca a " + oponente.getNombre() + " con " + arma.getNombre()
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