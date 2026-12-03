package logica;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import modelo.ArteMarcial;
import modelo.GolpeStrategy;
import modelo.Jugador;
import modelo.ResultadoGolpe;

public class MotorBatalla {
    private final FabricaArtesMarciales fabrica;
    private final List<ArteMarcial> catalogoArtes;
    private final Jugador jugador1;
    private final Jugador jugador2;
    private final List<String> bitacoraMemoria;
    private int numeroAtaque;

    public MotorBatalla() {
        this.fabrica = new FabricaArtesMarciales();
        this.catalogoArtes = fabrica.crearCatalogoDiezArtes();
        this.jugador1 = new Jugador("Player 1");
        this.jugador2 = new Jugador("Player 2");
        this.bitacoraMemoria = new ArrayList<>();
        iniciarPartida();
    }

    public final void iniciarPartida() {
        jugador1.reiniciarVida();
        jugador2.reiniciarVida();
        bitacoraMemoria.clear();
        numeroAtaque = 0;
        reasignarJugador1();
        reasignarJugador2();
        registrarBitacora("=== Nueva partida iniciada (Vida inicial: " + Jugador.VIDA_INICIAL + ") ===");
    }

    public void reasignarJugador1() {
        jugador1.setArtesAsignadas(fabrica.seleccionarTresAleatorias(catalogoArtes));
        registrarBitacora("Player 1 reasignó sus artes marciales: " + resumenArtes(jugador1));
    }

    public void reasignarJugador2() {
        jugador2.setArtesAsignadas(fabrica.seleccionarTresAleatorias(catalogoArtes));
        registrarBitacora("Player 2 reasignó sus artes marciales: " + resumenArtes(jugador2));
    }

    private String resumenArtes(Jugador j) {
        List<String> nombres = new ArrayList<>();
        for (ArteMarcial a : j.getArtesAsignadas()) {
            nombres.add(a.getNombre());
        }
        return String.join(", ", nombres);
    }

    public String ejecutarAtaqueJugador1(ArteMarcial arteElegido) {
        if (!juegoActivo()) {
            return "La partida ya finalizó. Reinicia para jugar de nuevo.";
        }
        if (arteElegido == null) {
            return "Selecciona un arte marcial para Player 1.";
        }

        int cantidadGolpes = ThreadLocalRandom.current().nextInt(3, 7); // 3 a 6 golpes
        List<ResultadoGolpe> resultados = new ArrayList<>();

        for (int i = 0; i < cantidadGolpes; i++) {
            GolpeStrategy golpe = arteElegido.getGolpeAleatorio();
            resultados.add(golpe.ejecutar(arteElegido.getNombre(), jugador1, jugador2));
        }

        return formatearCombo("Player 1", resultados);
    }

    public String ejecutarAtaqueJugador2Aleatorio() {
        if (!juegoActivo()) {
            return "La partida ya finalizó. Reinicia para jugar de nuevo.";
        }

        int cantidadGolpes = ThreadLocalRandom.current().nextInt(3, 7); // 3 a 6 golpes
        List<ResultadoGolpe> resultados = new ArrayList<>();
        List<ArteMarcial> disponibles = jugador2.getArtesAsignadas().isEmpty()
                ? catalogoArtes
                : jugador2.getArtesAsignadas();

        for (int i = 0; i < cantidadGolpes; i++) {
            ArteMarcial arteRandom = disponibles.get(ThreadLocalRandom.current().nextInt(disponibles.size()));
            GolpeStrategy golpeRandom = arteRandom.getGolpeAleatorio();
            resultados.add(golpeRandom.ejecutar(arteRandom.getNombre(), jugador2, jugador1));
        }

        return formatearCombo("Player 2", resultados);
    }

    private String formatearCombo(String nombreAtacante, List<ResultadoGolpe> resultados) {
        numeroAtaque++;
        int danoAcumulado = 0;
        int curacionAcumulada = 0;
        List<String> secuencia = new ArrayList<>();
        List<String> efectos = new ArrayList<>();

        for (ResultadoGolpe r : resultados) {
            secuencia.add(r.getNombreArte() + " - " + r.getNombreGolpe() + " (" + r.getDanoTotalEnemigo() + ")");
            danoAcumulado += r.getDanoTotalEnemigo();
            curacionAcumulada += r.getCuracionPropio();
            if (r.getCuracionPropio() > 0) {
                efectos.add(r.getNombreGolpe() + " cura +" + r.getCuracionPropio() + " a " + nombreAtacante);
            }
            if (r.getDanoExtraEnemigo() > 0) {
                efectos.add(r.getNombreGolpe() + " suma +" + r.getDanoExtraEnemigo() + " daño extra");
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("#").append(numeroAtaque).append(" [").append(nombreAtacante).append("] Combo (")
                .append(resultados.size()).append(" golpes): ")
                .append(String.join(" -> ", secuencia))
                .append(" | Daño total: ").append(danoAcumulado);

        if (curacionAcumulada > 0) {
            sb.append(" | Curación: +").append(curacionAcumulada);
        }
        if (!efectos.isEmpty()) {
            sb.append(" | Efectos: ").append(String.join("; ", efectos));
        }
        sb.append(" | Vidas -> P1: ").append(jugador1.getVida())
                .append(", P2: ").append(jugador2.getVida());

        String entrada = sb.toString();
        registrarBitacora(entrada);

        if (!jugador1.estaVivo()) {
            registrarBitacora(">>> FIN DEL JUEGO: ¡Gana Player 2! (Player 1 llegó a " + jugador1.getVida() + " de vida)");
        } else if (!jugador2.estaVivo()) {
            registrarBitacora(">>> FIN DEL JUEGO: ¡Gana Player 1! (Player 2 llegó a " + jugador2.getVida() + " de vida)");
        }

        return entrada;
    }

    private void registrarBitacora(String texto) {
        bitacoraMemoria.add(texto);
    }

    public boolean juegoActivo() {
        return jugador1.estaVivo() && jugador2.estaVivo();
    }

    public Jugador getJugador1() { return jugador1; }
    public Jugador getJugador2() { return jugador2; }
    public List<String> getBitacoraMemoria() { return bitacoraMemoria; }
}
