package modelo;

public class GolpeNormalStrategy implements GolpeStrategy {
    private final String nombre;
    private final int poderBase;

    public GolpeNormalStrategy(String nombre, int poderBase) {
        if (poderBase < 5 || poderBase > 50) {
            throw new IllegalArgumentException("El poder del golpe debe estar entre 5 y 50.");
        }
        this.nombre = nombre;
        this.poderBase = poderBase;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public int getPoderBase() {
        return poderBase;
    }

    @Override
    public ResultadoGolpe ejecutar(String nombreArte, Jugador atacante, Jugador defensor) {
        defensor.recibirDano(poderBase);
        return new ResultadoGolpe(nombreArte, nombre, poderBase, 0, 0);
    }
}
