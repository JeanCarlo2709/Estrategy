package modelo;

import java.util.ArrayList;
import java.util.List;

public class Jugador {
    public static final int VIDA_INICIAL = 200;

    private final String nombre;
    private int vida;
    private List<ArteMarcial> artesAsignadas;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.vida = VIDA_INICIAL;
        this.artesAsignadas = new ArrayList<>();
    }

    public void reiniciarVida() {
        this.vida = VIDA_INICIAL;
    }

    public void recibirDano(int cantidad) {
        this.vida -= Math.max(0, cantidad);
    }

    public void curar(int cantidad) {
        this.vida += Math.max(0, cantidad);
    }

    public boolean estaVivo() {
        return this.vida > 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public List<ArteMarcial> getArtesAsignadas() {
        return artesAsignadas;
    }

    public void setArtesAsignadas(List<ArteMarcial> artesAsignadas) {
        this.artesAsignadas = new ArrayList<>(artesAsignadas);
    }
}
