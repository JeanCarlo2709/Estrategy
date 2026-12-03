package modelo;

public class ResultadoGolpe {
    private final String nombreArte;
    private final String nombreGolpe;
    private final int danoBase;
    private final int danoExtraEnemigo;
    private final int curacionPropio;

    public ResultadoGolpe(String nombreArte, String nombreGolpe, int danoBase, int danoExtraEnemigo, int curacionPropio) {
        this.nombreArte = nombreArte;
        this.nombreGolpe = nombreGolpe;
        this.danoBase = danoBase;
        this.danoExtraEnemigo = danoExtraEnemigo;
        this.curacionPropio = curacionPropio;
    }

    public int getDanoTotalEnemigo() {
        return danoBase + danoExtraEnemigo;
    }

    public String getNombreArte() { return nombreArte; }
    public String getNombreGolpe() { return nombreGolpe; }
    public int getDanoBase() { return danoBase; }
    public int getDanoExtraEnemigo() { return danoExtraEnemigo; }
    public int getCuracionPropio() { return curacionPropio; }
}
