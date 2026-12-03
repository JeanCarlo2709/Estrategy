package modelo;

public class GolpeEspecialStrategy implements GolpeStrategy {
    private final String nombre;
    private final int poderBase;
    private final int curacionAtacante;
    private final int danoAdicionalDefensor;

    public GolpeEspecialStrategy(String nombre, int poderBase, int curacionAtacante, int danoAdicionalDefensor) {
        if (poderBase < 5 || poderBase > 50) {
            throw new IllegalArgumentException("El poder del golpe debe estar entre 5 y 50.");
        }
        this.nombre = nombre;
        this.poderBase = poderBase;
        this.curacionAtacante = Math.max(0, curacionAtacante);
        this.danoAdicionalDefensor = Math.max(0, danoAdicionalDefensor);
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
        int totalDano = poderBase + danoAdicionalDefensor;
        defensor.recibirDano(totalDano);
        if (curacionAtacante > 0) {
            atacante.curar(curacionAtacante);
        }
        return new ResultadoGolpe(nombreArte, nombre, poderBase, danoAdicionalDefensor, curacionAtacante);
    }
}
