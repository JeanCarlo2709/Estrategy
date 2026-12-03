package modelo;

public interface GolpeStrategy {
    String getNombre();
    int getPoderBase();
    ResultadoGolpe ejecutar(String nombreArte, Jugador atacante, Jugador defensor);
}
