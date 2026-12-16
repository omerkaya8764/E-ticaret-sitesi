import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.geom.RoundRectangle2D;
// ARAYÜZ BİLGİM OLMADIĞI İÇİN COPY PASTE
public final class ModernTema {

    public static final Color ARKA_PLAN = new Color(15, 23, 42);
    public static final Color KART_ARKA = new Color(30, 41, 59);
    public static final Color TUVAL_ARKA = new Color(11, 18, 32);
    public static final Color KENARLIK = new Color(51, 65, 85);
    public static final Color YUMUSAK_YAZI = new Color(148, 163, 184);
    public static final Color VURGU_TURKUAZ = new Color(6, 182, 212);

    private ModernTema() {
    }

    public static void escKapat(JDialog dialog) {
        dialog.getRootPane().registerKeyboardAction(
                e -> dialog.dispose(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );
    }

    public static JTextField yuvarlakMetinKutusu(String placeholder, int genislik) {
        JTextField tf = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(TUVAL_ARKA);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                g2.setColor(KENARLIK);
                g2.draw(new RoundRectangle2D.Float(0.5f, 0.5f, getWidth() - 1f, getHeight() - 1f, 12, 12));
                g2.dispose();

                super.paintComponent(g);

                if (getText().isEmpty() && !isFocusOwner()) {
                    Graphics2D gHint = (Graphics2D) g.create();
                    gHint.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    gHint.setColor(YUMUSAK_YAZI);
                    gHint.setFont(getFont().deriveFont(Font.ITALIC));
                    Insets ins = getInsets();
                    int y = getHeight() / 2 + gHint.getFontMetrics().getAscent() / 2 - 2;
                    gHint.drawString(placeholder, ins.left + 2, y);
                    gHint.dispose();
                }
            }
        };
        tf.setOpaque(false);
        tf.setForeground(Color.WHITE);
        tf.setCaretColor(VURGU_TURKUAZ);
        tf.setPreferredSize(new Dimension(genislik, 34));
        tf.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
        return tf;
    }

    public static JButton vurguButonu(String metin) {
        JButton btn = new JButton(metin) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color renk;
                if (getModel().isPressed()) {
                    renk = VURGU_TURKUAZ.darker();
                } else if (getModel().isRollover()) {
                    renk = VURGU_TURKUAZ.brighter();
                } else {
                    renk = VURGU_TURKUAZ;
                }
                g2.setColor(renk);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setForeground(ARKA_PLAN);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        return btn;
    }

    public static JButton ikincilButonu(String metin) {
        JButton btn = new JButton(metin) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? KENARLIK : KART_ARKA);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                g2.setColor(KENARLIK);
                g2.draw(new RoundRectangle2D.Float(0.5f, 0.5f, getWidth() - 1f, getHeight() - 1f, 12, 12));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        return btn;
    }
}
