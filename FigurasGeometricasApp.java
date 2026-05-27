import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
 
// ═══════════════════════════════════════════════════════════════════════════════
// JERARQUÍA DE CLASES
// ═══════════════════════════════════════════════════════════════════════════════
 
abstract class FiguraGeometrica {
    public abstract String getNombre();
    public abstract double calcularVolumen();
    public abstract double calcularSuperficie();
}
 
class Cilindro extends FiguraGeometrica {
    private final double radio, altura;
    public Cilindro(double radio, double altura) {
        if (radio <= 0 || altura <= 0)
            throw new IllegalArgumentException("Radio y altura deben ser positivos.");
        this.radio = radio; this.altura = altura;
    }
    @Override public String getNombre() { return "Cilindro"; }
    @Override public double calcularVolumen()    { return Math.PI * radio * radio * altura; }
    @Override public double calcularSuperficie() { return 2 * Math.PI * radio * (radio + altura); }
}
 
class Esfera extends FiguraGeometrica {
    private final double radio;
    public Esfera(double radio) {
        if (radio <= 0) throw new IllegalArgumentException("El radio debe ser positivo.");
        this.radio = radio;
    }
    @Override public String getNombre() { return "Esfera"; }
    @Override public double calcularVolumen()    { return (4.0 / 3.0) * Math.PI * Math.pow(radio, 3); }
    @Override public double calcularSuperficie() { return 4 * Math.PI * radio * radio; }
}
 
class Piramide extends FiguraGeometrica {
    private final double base, altura, apotema;
    public Piramide(double base, double altura, double apotema) {
        if (base <= 0 || altura <= 0 || apotema <= 0)
            throw new IllegalArgumentException("Base, altura y apotema deben ser positivos.");
        this.base = base; this.altura = altura; this.apotema = apotema;
    }
    @Override public String getNombre() { return "Piramide"; }
    @Override public double calcularVolumen()    { return (1.0 / 3.0) * base * base * altura; }
    @Override public double calcularSuperficie() { return (base * base) + (2 * base * apotema); }
}
 
// ===============================================================================
// INTERFAZ GRAFICA
// ===============================================================================
 
public class FigurasGeometricasApp extends JFrame {
 
    private static final Color BG       = new Color(15, 20, 30);
    private static final Color SURFACE  = new Color(24, 32, 46);
    private static final Color SURFACE2 = new Color(32, 42, 60);
    private static final Color BORDER_C = new Color(50, 65, 90);
    private static final Color ACCENT   = new Color(64, 196, 255);
    private static final Color ACCENT2  = new Color(100, 220, 160);
    private static final Color ACCENT3  = new Color(255, 160, 80);
    private static final Color TEXT     = new Color(220, 230, 245);
    private static final Color TEXT_DIM = new Color(120, 140, 170);
 
    private JTextField txtCilRadio, txtCilAltura;
    private JLabel     lblCilVol,   lblCilSup;
 
    private JTextField txtEsfRadio;
    private JLabel     lblEsfVol, lblEsfSup;
 
    private JTextField txtPirBase, txtPirAltura, txtPirApotema;
    private JLabel     lblPirVol, lblPirSup;
 
    public FigurasGeometricasApp() {
        setTitle("Figuras Geometricas - Volumen & Superficie");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);
 
        add(buildHeader(), BorderLayout.NORTH);
        add(buildTabs(),   BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);
 
        pack();
        setMinimumSize(new Dimension(520, 560));
        setLocationRelativeTo(null);
        setVisible(true);
    }
 
    private JPanel buildHeader() {
        JPanel p = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, new Color(20, 35, 60), getWidth(), 0, new Color(10, 25, 45)));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(ACCENT);
                g2.setStroke(new BasicStroke(2f));
                g2.drawLine(0, getHeight() - 1, getWidth(), getHeight() - 1);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(22, 28, 18, 28));
 
        JLabel title = new JLabel("Calculadora de Figuras Geometricas");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
 
        JLabel sub = new JLabel("Cilindro  Esfera  Piramide  -  volumen y superficie");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(TEXT_DIM);
 
        JPanel texts = new JPanel();
        texts.setLayout(new BoxLayout(texts, BoxLayout.Y_AXIS));
        texts.setOpaque(false);
        texts.add(title);
        texts.add(Box.createVerticalStrut(4));
        texts.add(sub);
        p.add(texts, BorderLayout.CENTER);
        return p;
    }
 
    private JTabbedPane buildTabs() {
        JTabbedPane tabs = new JTabbedPane(JTabbedPane.TOP);
        tabs.setBackground(BG);
        tabs.setForeground(TEXT);
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabs.setBorder(new EmptyBorder(10, 18, 10, 18));
        tabs.addTab("Cilindro", buildCilindroPanel());
        tabs.addTab("Esfera",   buildEsferaPanel());
        tabs.addTab("Piramide", buildPiramidePanel());
        return tabs;
    }
 
    private JPanel buildCilindroPanel() {
        JPanel outer = tabContainer();
        JPanel inputs = sectionPanel("Parametros");
        txtCilRadio  = addField(inputs, "Radio (cm):");
        txtCilAltura = addField(inputs, "Altura (cm):");
        outer.add(inputs);
        outer.add(Box.createVerticalStrut(14));
        JButton btn = buildButton("Calcular Cilindro", ACCENT);
        btn.addActionListener(e -> {
            try {
                Cilindro c = new Cilindro(
                    parsePos(txtCilRadio.getText(),  "Radio"),
                    parsePos(txtCilAltura.getText(), "Altura"));
                lblCilVol.setText(fmt(c.calcularVolumen()));
                lblCilSup.setText(fmt(c.calcularSuperficie()));
            } catch (Exception ex) { error(ex.getMessage()); }
        });
        outer.add(btn);
        outer.add(Box.createVerticalStrut(16));
        JPanel res = sectionPanel("Resultados");
        lblCilVol = addResult(res, "Volumen (cm3):",    ACCENT);
        lblCilSup = addResult(res, "Superficie (cm2):", ACCENT2);
        outer.add(res);
        return wrap(outer);
    }
 
    private JPanel buildEsferaPanel() {
        JPanel outer = tabContainer();
        JPanel inputs = sectionPanel("Parametros");
        txtEsfRadio = addField(inputs, "Radio (cm):");
        outer.add(inputs);
        outer.add(Box.createVerticalStrut(14));
        JButton btn = buildButton("Calcular Esfera", ACCENT2);
        btn.addActionListener(e -> {
            try {
                Esfera es = new Esfera(parsePos(txtEsfRadio.getText(), "Radio"));
                lblEsfVol.setText(fmt(es.calcularVolumen()));
                lblEsfSup.setText(fmt(es.calcularSuperficie()));
            } catch (Exception ex) { error(ex.getMessage()); }
        });
        outer.add(btn);
        outer.add(Box.createVerticalStrut(16));
        JPanel res = sectionPanel("Resultados");
        lblEsfVol = addResult(res, "Volumen (cm3):",    ACCENT2);
        lblEsfSup = addResult(res, "Superficie (cm2):", ACCENT);
        outer.add(res);
        return wrap(outer);
    }
 
    private JPanel buildPiramidePanel() {
        JPanel outer = tabContainer();
        JPanel inputs = sectionPanel("Parametros");
        txtPirBase    = addField(inputs, "Base (cm):");
        txtPirAltura  = addField(inputs, "Altura (cm):");
        txtPirApotema = addField(inputs, "Apotema (cm):");
        outer.add(inputs);
        outer.add(Box.createVerticalStrut(14));
        JButton btn = buildButton("Calcular Piramide", ACCENT3);
        btn.addActionListener(e -> {
            try {
                Piramide p = new Piramide(
                    parsePos(txtPirBase.getText(),    "Base"),
                    parsePos(txtPirAltura.getText(),  "Altura"),
                    parsePos(txtPirApotema.getText(), "Apotema"));
                lblPirVol.setText(fmt(p.calcularVolumen()));
                lblPirSup.setText(fmt(p.calcularSuperficie()));
            } catch (Exception ex) { error(ex.getMessage()); }
        });
        outer.add(btn);
        outer.add(Box.createVerticalStrut(16));
        JPanel res = sectionPanel("Resultados");
        lblPirVol = addResult(res, "Volumen (cm3):",    ACCENT3);
        lblPirSup = addResult(res, "Superficie (cm2):", ACCENT2);
        outer.add(res);
        return wrap(outer);
    }
 
    private JPanel buildFooter() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER));
        p.setBackground(SURFACE);
        p.setBorder(new EmptyBorder(8, 0, 8, 0));
        JLabel lbl = new JLabel("Cilindro: V=pi*r2*h   |   Esfera: V=4/3*pi*r3   |   Piramide: V=1/3*b2*h");
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lbl.setForeground(TEXT_DIM);
        p.add(lbl);
        return p;
    }
 
    // ── Helpers ───────────────────────────────────────────────────────────────
    private JPanel tabContainer() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(BG);
        p.setBorder(new EmptyBorder(18, 22, 18, 22));
        return p;
    }
 
    private JPanel wrap(JPanel inner) {
        JPanel w = new JPanel(new BorderLayout());
        w.setBackground(BG);
        w.add(inner, BorderLayout.NORTH);
        return w;
    }
 
    private JPanel sectionPanel(String titulo) {
        JPanel p = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(SURFACE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(BORDER_C);
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.dispose();
            }
        };
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(14, 16, 14, 16));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        JLabel lbl = new JLabel(titulo.toUpperCase());
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lbl.setForeground(TEXT_DIM);
        lbl.setBorder(new EmptyBorder(0, 0, 8, 0));
        p.add(lbl);
        return p;
    }
 
    private JTextField addField(JPanel parent, String etiqueta) {
        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        row.setBorder(new EmptyBorder(3, 0, 3, 0));
 
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(TEXT_DIM);
        lbl.setPreferredSize(new Dimension(110, 20));
 
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tf.setForeground(TEXT);
        tf.setBackground(SURFACE2);
        tf.setCaretColor(ACCENT);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_C, 1, true),
                new EmptyBorder(6, 10, 6, 10)));
        tf.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) {
                tf.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(ACCENT, 1, true),
                        new EmptyBorder(6, 10, 6, 10)));
            }
            @Override public void focusLost(FocusEvent e) {
                tf.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER_C, 1, true),
                        new EmptyBorder(6, 10, 6, 10)));
            }
        });
        row.add(lbl, BorderLayout.WEST);
        row.add(tf,  BorderLayout.CENTER);
        parent.add(row);
        return tf;
    }
 
    private JLabel addResult(JPanel parent, String etiqueta, Color color) {
        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        row.setBorder(new EmptyBorder(4, 0, 4, 0));
 
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(TEXT_DIM);
        lbl.setPreferredSize(new Dimension(140, 20));
 
        JLabel val = new JLabel("---");
        val.setFont(new Font("Segoe UI", Font.BOLD, 18));
        val.setForeground(color);
        val.setHorizontalAlignment(SwingConstants.RIGHT);
 
        row.add(lbl, BorderLayout.WEST);
        row.add(val, BorderLayout.CENTER);
        parent.add(row);
        return val;
    }
 
    private JButton buildButton(String texto, Color acento) {
        JButton btn = new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color c = getModel().isPressed() ? acento.darker()
                        : getModel().isRollover() ? acento.brighter() : acento;
                g2.setColor(c);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(BG);
        btn.setBackground(acento);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorder(new EmptyBorder(10, 0, 10, 0));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        return btn;
    }
 
    private double parsePos(String texto, String campo) {
        texto = texto.trim().replace(',', '.');
        if (texto.isEmpty())
            throw new IllegalArgumentException(campo + " no puede estar vacio.");
        double v;
        try { v = Double.parseDouble(texto); }
        catch (NumberFormatException e) {
            throw new IllegalArgumentException(campo + " debe ser un numero valido.");
        }
        if (v <= 0)
            throw new IllegalArgumentException(campo + " debe ser mayor que cero.");
        return v;
    }
 
    private String fmt(double v) { return String.format("%.4f", v); }
 
    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error de entrada", JOptionPane.ERROR_MESSAGE);
    }
 
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}
        SwingUtilities.invokeLater(FigurasGeometricasApp::new);
    }
}