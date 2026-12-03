package vista;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import logica.MotorBatalla;
import modelo.ArteMarcial;
import modelo.GolpeStrategy;

public class VentanaBatalla extends JFrame {
    private final MotorBatalla motor;
    private final JLabel lblVidaJ1;
    private final JLabel lblVidaJ2;
    private final JComboBox<ArteMarcial> cmbArtesJ1;
    private final JLabel lblImagenJ1;
    private final JLabel lblGolpesJ1;
    private final JPanel panelImagenesJ2;
    private final JLabel lblArtesJ2;
    private final JTextArea txtBitacora;
    private final JButton btnAtacarJ1;
    private final JButton btnAtacarJ2;

    public VentanaBatalla() {
        this.motor = new MotorBatalla();

        setTitle("Patrón Strategy - Combate de Artes Marciales");
        setSize(900, 640);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel superior: Vidas
        JPanel panelVidas = new JPanel(new GridLayout(1, 2, 10, 10));
        panelVidas.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        lblVidaJ1 = new JLabel("", SwingConstants.CENTER);
        lblVidaJ1.setFont(new Font("SansSerif", Font.BOLD, 17));
        lblVidaJ2 = new JLabel("", SwingConstants.CENTER);
        lblVidaJ2.setFont(new Font("SansSerif", Font.BOLD, 17));

        panelVidas.add(lblVidaJ1);
        panelVidas.add(lblVidaJ2);
        add(panelVidas, BorderLayout.NORTH);

        // Panel central: Controles de J1 y J2 + Bitácora
        JPanel panelCentro = new JPanel(new BorderLayout(10, 10));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        JPanel panelJugadores = new JPanel(new GridLayout(1, 2, 10, 10));

        // Controles Player 1
        JPanel panelJ1 = new JPanel(new BorderLayout(6, 6));
        panelJ1.setBorder(BorderFactory.createTitledBorder("Player 1 (Selecciona arte y combo 3-6)"));

        JPanel superiorJ1 = new JPanel(new GridLayout(2, 1, 4, 4));
        superiorJ1.add(new JLabel("Seleccionar arte marcial:"));
        cmbArtesJ1 = new JComboBox<>();
        superiorJ1.add(cmbArtesJ1);

        JPanel centroJ1 = new JPanel(new BorderLayout(4, 4));
        lblImagenJ1 = new JLabel("", SwingConstants.CENTER);
        lblImagenJ1.setPreferredSize(new Dimension(110, 95));
        lblGolpesJ1 = new JLabel("", SwingConstants.CENTER);
        lblGolpesJ1.setFont(new Font("SansSerif", Font.PLAIN, 11));
        centroJ1.add(lblImagenJ1, BorderLayout.CENTER);
        centroJ1.add(lblGolpesJ1, BorderLayout.SOUTH);

        JPanel botonesJ1 = new JPanel(new GridLayout(1, 2, 6, 6));
        btnAtacarJ1 = new JButton("Atacar");
        JButton btnReasignarJ1 = new JButton("Re Asignar");
        botonesJ1.add(btnAtacarJ1);
        botonesJ1.add(btnReasignarJ1);

        panelJ1.add(superiorJ1, BorderLayout.NORTH);
        panelJ1.add(centroJ1, BorderLayout.CENTER);
        panelJ1.add(botonesJ1, BorderLayout.SOUTH);

        // Controles Player 2
        JPanel panelJ2 = new JPanel(new BorderLayout(6, 6));
        panelJ2.setBorder(BorderFactory.createTitledBorder("Player 2 (Ataque aleatorio 3-6 golpes)"));

        lblArtesJ2 = new JLabel("", SwingConstants.CENTER);
        panelImagenesJ2 = new JPanel(new GridLayout(1, 3, 6, 6));
        panelImagenesJ2.setPreferredSize(new Dimension(120, 115));

        JPanel botonesJ2 = new JPanel(new GridLayout(1, 2, 6, 6));
        btnAtacarJ2 = new JButton("Atacar Aleatorio");
        JButton btnReasignarJ2 = new JButton("Re Asignar");
        botonesJ2.add(btnAtacarJ2);
        botonesJ2.add(btnReasignarJ2);

        panelJ2.add(lblArtesJ2, BorderLayout.NORTH);
        panelJ2.add(panelImagenesJ2, BorderLayout.CENTER);
        panelJ2.add(botonesJ2, BorderLayout.SOUTH);

        panelJugadores.add(panelJ1);
        panelJugadores.add(panelJ2);
        panelCentro.add(panelJugadores, BorderLayout.NORTH);

        // Bitácora en memoria
        txtBitacora = new JTextArea();
        txtBitacora.setEditable(false);
        txtBitacora.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollBitacora = new JScrollPane(txtBitacora);
        scrollBitacora.setBorder(BorderFactory.createTitledBorder("Bitácora de golpes (en memoria)"));
        panelCentro.add(scrollBitacora, BorderLayout.CENTER);

        add(panelCentro, BorderLayout.CENTER);

        // Panel inferior: Reiniciar
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnReiniciar = new JButton("Nueva Partida");
        panelInferior.add(btnReiniciar);
        add(panelInferior, BorderLayout.SOUTH);

        // Eventos
        cmbArtesJ1.addActionListener(e -> actualizarVistaJugador1());

        btnAtacarJ1.addActionListener(e -> {
            ArteMarcial seleccionada = (ArteMarcial) cmbArtesJ1.getSelectedItem();
            motor.ejecutarAtaqueJugador1(seleccionada);
            refrescarPantalla();
        });

        btnAtacarJ2.addActionListener(e -> {
            motor.ejecutarAtaqueJugador2Aleatorio();
            refrescarPantalla();
        });

        btnReasignarJ1.addActionListener(e -> {
            motor.reasignarJugador1();
            refrescarPantalla();
        });

        btnReasignarJ2.addActionListener(e -> {
            motor.reasignarJugador2();
            refrescarPantalla();
        });

        btnReiniciar.addActionListener(e -> {
            motor.iniciarPartida();
            refrescarPantalla();
        });

        refrescarPantalla();
    }

    /**
     * Genera en memoria un ícono gráfico básico (sin depender de archivos externos en disco).
     */
    private ImageIcon generarIconoBasico(String nombreArte, int ancho, int alto) {
        BufferedImage img = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color[] paleta = {
            new Color(183, 28, 28),
            new Color(21, 101, 192),
            new Color(46, 125, 50),
            new Color(230, 81, 0),
            new Color(106, 27, 154),
            new Color(0, 105, 92)
        };
        Color base = paleta[Math.abs(nombreArte.hashCode()) % paleta.length];

        g2.setColor(base);
        g2.fillRoundRect(4, 4, ancho - 8, alto - 8, 16, 16);

        g2.setColor(new Color(255, 255, 255, 210));
        g2.setStroke(new BasicStroke(2.5f));
        int cx = ancho / 2;
        int cy = alto / 2 - 8;
        // Silueta minimalista de artista marcial (cabeza, torso, guardia)
        g2.drawOval(cx - 7, cy - 18, 14, 14);
        g2.drawLine(cx, cy - 4, cx, cy + 12);
        g2.drawLine(cx, cy + 1, cx - 12, cy - 5);
        g2.drawLine(cx, cy + 1, cx + 13, cy - 7);
        g2.drawLine(cx, cy + 12, cx - 10, cy + 24);
        g2.drawLine(cx, cy + 12, cx + 12, cy + 20);

        g2.setFont(new Font("SansSerif", Font.BOLD, 11));
        int textWidth = g2.getFontMetrics().stringWidth(nombreArte);
        g2.drawString(nombreArte, Math.max(8, (ancho - textWidth) / 2), alto - 10);

        g2.dispose();
        return new ImageIcon(img);
    }

    private void actualizarVistaJugador1() {
        ArteMarcial seleccionada = (ArteMarcial) cmbArtesJ1.getSelectedItem();
        if (seleccionada == null) {
            lblImagenJ1.setIcon(null);
            lblGolpesJ1.setText("");
            return;
        }
        lblImagenJ1.setIcon(generarIconoBasico(seleccionada.getNombre(), 125, 82));

        StringBuilder golpesTxt = new StringBuilder("Golpes: ");
        List<GolpeStrategy> golpes = seleccionada.getGolpes();
        for (int i = 0; i < golpes.size(); i++) {
            if (i > 0) golpesTxt.append(" | ");
            golpesTxt.append(golpes.get(i).getNombre()).append(" (").append(golpes.get(i).getPoderBase()).append(")");
        }
        lblGolpesJ1.setText(golpesTxt.toString());
    }

    private void actualizarVistaJugador2() {
        List<ArteMarcial> artesJ2 = motor.getJugador2().getArtesAsignadas();
        StringBuilder texto = new StringBuilder("Artes: ");
        panelImagenesJ2.removeAll();

        for (int i = 0; i < artesJ2.size(); i++) {
            ArteMarcial arte = artesJ2.get(i);
            if (i > 0) texto.append(" | ");
            texto.append(arte.getNombre());

            JLabel lblArte = new JLabel("", SwingConstants.CENTER);
            lblArte.setIcon(generarIconoBasico(arte.getNombre(), 95, 85));
            panelImagenesJ2.add(lblArte);
        }

        lblArtesJ2.setText(texto.toString());
        panelImagenesJ2.revalidate();
        panelImagenesJ2.repaint();
    }

    private void refrescarPantalla() {
        lblVidaJ1.setText("Player 1: " + motor.getJugador1().getVida() + " / 200 HP");
        lblVidaJ2.setText("Player 2: " + motor.getJugador2().getVida() + " / 200 HP");

        ArteMarcial previa = (ArteMarcial) cmbArtesJ1.getSelectedItem();
        cmbArtesJ1.removeAllItems();
        for (ArteMarcial arte : motor.getJugador1().getArtesAsignadas()) {
            cmbArtesJ1.addItem(arte);
        }
        if (previa != null) {
            for (int i = 0; i < cmbArtesJ1.getItemCount(); i++) {
                if (cmbArtesJ1.getItemAt(i).getNombre().equals(previa.getNombre())) {
                    cmbArtesJ1.setSelectedIndex(i);
                    break;
                }
            }
        }
        actualizarVistaJugador1();
        actualizarVistaJugador2();

        StringBuilder sb = new StringBuilder();
        for (String linea : motor.getBitacoraMemoria()) {
            sb.append(linea).append("\n");
        }
        txtBitacora.setText(sb.toString());
        txtBitacora.setCaretPosition(txtBitacora.getDocument().getLength());

        boolean activo = motor.juegoActivo();
        btnAtacarJ1.setEnabled(activo);
        btnAtacarJ2.setEnabled(activo);

        if (!activo) {
            String ganador = motor.getJugador1().estaVivo() ? "¡Player 1 ha ganado!" : "¡Player 2 ha ganado!";
            JOptionPane.showMessageDialog(this, ganador, "Fin del combate", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaBatalla().setVisible(true));
    }
}
