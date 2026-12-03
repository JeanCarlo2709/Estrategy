package logica;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import modelo.ArteMarcial;
import modelo.GolpeEspecialStrategy;
import modelo.GolpeNormalStrategy;

public class FabricaArtesMarciales {

    public List<ArteMarcial> crearCatalogoDiezArtes() {
        List<ArteMarcial> artes = new ArrayList<>();

        artes.add(new ArteMarcial("Karate", Arrays.asList(
                new GolpeNormalStrategy("Mae Geri", 15),
                new GolpeEspecialStrategy("Yoko Geri", 18, 10, 0),
                new GolpeNormalStrategy("Mawashi Geri", 30)
        )));

        artes.add(new ArteMarcial("Box", Arrays.asList(
                new GolpeNormalStrategy("Jab", 10),
                new GolpeNormalStrategy("Gancho", 15),
                new GolpeEspecialStrategy("Uppercut", 25, 0, 5)
        )));

        artes.add(new ArteMarcial("Kung Fu", Arrays.asList(
                new GolpeNormalStrategy("Ch'ien", 12),
                new GolpeNormalStrategy("Kuan Tsu", 18),
                new GolpeEspecialStrategy("Pei Tsu", 22, 10, 5)
        )));

        artes.add(new ArteMarcial("Capoeira", Arrays.asList(
                new GolpeNormalStrategy("Armada", 16),
                new GolpeNormalStrategy("Martillo", 20),
                new GolpeEspecialStrategy("Ponteira", 14, 8, 0)
        )));

        artes.add(new ArteMarcial("Judo", Arrays.asList(
                new GolpeNormalStrategy("Tai-Otoshi", 15),
                new GolpeEspecialStrategy("Koshi-Guruma", 19, 0, 6),
                new GolpeNormalStrategy("Osoto-Gari", 28)
        )));

        artes.add(new ArteMarcial("Taekwondo", Arrays.asList(
                new GolpeNormalStrategy("Dollyo Chagi", 17),
                new GolpeEspecialStrategy("Ap Chagi", 12, 10, 0),
                new GolpeNormalStrategy("Naeryo Chagi", 32)
        )));

        artes.add(new ArteMarcial("Wushu", Arrays.asList(
                new GolpeNormalStrategy("Barrido de Dragón", 14),
                new GolpeEspecialStrategy("Palma de Jade", 16, 12, 0),
                new GolpeNormalStrategy("Patada Tornado", 29)
        )));

        artes.add(new ArteMarcial("Sumo", Arrays.asList(
                new GolpeNormalStrategy("Tsuppari", 15),
                new GolpeEspecialStrategy("Harite", 20, 0, 8),
                new GolpeNormalStrategy("Yotsu-Zumo", 35)
        )));

        artes.add(new ArteMarcial("Aikido", Arrays.asList(
                new GolpeEspecialStrategy("Ikkyo", 12, 15, 0),
                new GolpeNormalStrategy("Kote-Gaeshi", 18),
                new GolpeEspecialStrategy("Irimi-Nage", 24, 5, 4)
        )));

        artes.add(new ArteMarcial("Sambo", Arrays.asList(
                new GolpeNormalStrategy("Proyección de Cadera", 16),
                new GolpeEspecialStrategy("Llave de Brazo", 21, 0, 5),
                new GolpeNormalStrategy("Golpe Recto", 26)
        )));

        return artes;
    }

    public List<ArteMarcial> seleccionarTresAleatorias(List<ArteMarcial> catalogo) {
        List<ArteMarcial> copia = new ArrayList<>(catalogo);
        Collections.shuffle(copia);
        return new ArrayList<>(copia.subList(0, 3));
    }
}
