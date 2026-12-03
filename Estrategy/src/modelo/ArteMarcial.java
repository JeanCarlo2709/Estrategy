package modelo;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class ArteMarcial {
    private final String nombre;
    private final List<GolpeStrategy> golpes;

    public ArteMarcial(String nombre, List<GolpeStrategy> golpes) {
        if (golpes == null || golpes.size() != 3) {
            throw new IllegalArgumentException("Cada arte marcial debe tener exactamente 3 golpes.");
        }
        this.nombre = nombre;
        this.golpes = golpes;
    }

    public String getNombre() {
        return nombre;
    }

    public List<GolpeStrategy> getGolpes() {
        return Collections.unmodifiableList(golpes);
    }

    public GolpeStrategy getGolpeAleatorio() {
        int idx = ThreadLocalRandom.current().nextInt(golpes.size());
        return golpes.get(idx);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
