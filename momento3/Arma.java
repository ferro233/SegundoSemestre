package momento3;

public class Arma {
    private String nombre;
    private int dano;        // dano al cuerpo
    private int danoCabeza;  // dano si es headshot

    public Arma(String nombre, int dano, int danoCabeza) {
        this.nombre = nombre;
        this.dano = dano;
        this.danoCabeza = danoCabeza;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDano() {
        return dano;
    }

    public int getDanoCabeza() {
        return danoCabeza;
    }
}