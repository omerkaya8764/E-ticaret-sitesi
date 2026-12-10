
import javax.swing.*;
import java.awt.*;
import java.util.Locale;


public class UrunGorselCizici extends JPanel {
    private String ad;
    private String kategori;

    public UrunGorselCizici(String ad, String kategori){
        this.ad = ad.toLowerCase();
        this.kategori= kategori.toLowerCase(Locale.ROOT);
        setPreferredSize(new Dimension(200,120));
        setBackground(new Color(248, 250, 252));
    }
// GORSEL ARAYUZ JAVA KEDNI KUTUPHANESI
@Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)  g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();
        int cx = w/2;
        int cy = h/2;

        g2.setColor(new Color (226,232,240));
        g2.fillOval(cx- 46, cy- 46, 92, 92);

    if (kategori.contains("telefon") || ad.contains("iphone") || ad.contains("galaxy")) {
        // Akıllı Telefon Çizimi
        g2.setColor(new Color(30, 41, 59));
        g2.fillRoundRect(cx - 22, cy - 40, 44, 80, 12, 12);
        g2.setPaint(new GradientPaint(cx - 18, cy - 35, new Color(56, 189, 248), cx + 18, cy + 35, new Color(129, 140, 248)));
        g2.fillRoundRect(cx - 19, cy - 36, 38, 72, 8, 8);
        g2.setColor(Color.BLACK);
        g2.fillRoundRect(cx - 7, cy - 33, 14, 4, 4, 4);

    } else if (ad.contains("laptop") || ad.contains("macbook") || kategori.contains("bilgisayar")) {
        // Laptop Çizimi
        g2.setColor(new Color(30, 41, 59));
        g2.fillRoundRect(cx - 38, cy - 28, 76, 48, 8, 8);
        g2.setPaint(new GradientPaint(cx - 34, cy - 24, new Color(249, 115, 22), cx + 34, cy + 16, new Color(236, 72, 153)));
        g2.fillRect(cx - 34, cy - 24, 68, 40);
        g2.setColor(new Color(148, 163, 184));
        g2.fillRoundRect(cx - 46, cy + 20, 92, 7, 4, 4);

    } else if (kategori.contains("ekran") || ad.contains("monitör")) {
        // Monitör Çizimi
        g2.setColor(new Color(15, 23, 42));
        g2.fillRoundRect(cx - 40, cy - 32, 80, 52, 6, 6);
        g2.setPaint(new GradientPaint(cx - 36, cy - 28, new Color(14, 165, 233), cx + 36, cy + 16, new Color(168, 85, 247)));
        g2.fillRect(cx - 36, cy - 28, 72, 44);
        g2.setColor(new Color(71, 85, 105));
        g2.fillRect(cx - 6, cy + 20, 12, 12);
        g2.fillRoundRect(cx - 20, cy + 30, 40, 5, 4, 4);

    } else if (ad.contains("klavye")) {
        // Mekanik Klavye Çizimi
        g2.setColor(new Color(30, 41, 59));
        g2.fillRoundRect(cx - 44, cy - 18, 88, 36, 8, 8);
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 8; col++) {
                g2.setColor((col == 0 || col == 7) ? new Color(249, 115, 22) : new Color(203, 213, 225));
                g2.fillRoundRect(cx - 38 + col * 10, cy - 12 + row * 9, 8, 6, 2, 2);
            }
        }

    } else if (ad.contains("mouse") && !ad.contains("mousepad")) {
        // Gaming Mouse Çizimi
        g2.setColor(new Color(30, 41, 59));
        g2.fillRoundRect(cx - 18, cy - 30, 36, 60, 26, 26);
        g2.setColor(new Color(168, 85, 247));
        g2.fillRoundRect(cx - 3, cy - 20, 6, 12, 4, 4);
        g2.drawArc(cx - 12, cy - 10, 24, 34, 180, 180);

    } else if (ad.contains("saat") || ad.contains("bileklik") || kategori.contains("giyilebilir")) {
        // Akıllı Saat Çizimi
        g2.setColor(new Color(51, 65, 85));
        g2.fillRect(cx - 11, cy - 42, 22, 84);
        g2.setColor(new Color(15, 23, 42));
        g2.fillRoundRect(cx - 20, cy - 22, 40, 44, 14, 14);
        g2.setColor(new Color(34, 197, 94));
        g2.drawOval(cx - 11, cy - 11, 22, 22);
        g2.drawLine(cx, cy, cx, cy - 7);
        g2.drawLine(cx, cy, cx + 6, cy);

    } else if (kategori.contains("ses") || ad.contains("kulaklık") || ad.contains("airpods") || ad.contains("hoparlör")) {
        // Kulaklık / Ses Cihazı Çizimi
        g2.setColor(new Color(37, 99, 235));
        g2.setStroke(new BasicStroke(5f));
        g2.drawArc(cx - 26, cy - 26, 52, 52, 0, 180);
        g2.setColor(new Color(30, 41, 59));
        g2.fillRoundRect(cx - 32, cy - 4, 14, 26, 10, 10);
        g2.fillRoundRect(cx + 18, cy - 4, 14, 26, 10, 10);

    } else if (kategori.contains("konsol") || ad.contains("playstation") || ad.contains("xbox") || ad.contains("dualsense")) {
        // Oyun Konsolu / Kolu Çizimi
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(cx - 14, cy - 36, 28, 72, 10, 10);
        g2.setColor(new Color(15, 23, 42));
        g2.fillRect(cx - 4, cy - 34, 8, 68);
        g2.setColor(new Color(59, 130, 246));
        g2.fillRect(cx - 6, cy - 30, 2, 55);

    } else {
        // Diğer Donanım / Aksesuar Ürünleri İçin Modern Paket İkonu
        g2.setColor(new Color(234, 88, 12));
        g2.fillRoundRect(cx - 26, cy - 24, 52, 48, 12, 12);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Segoe UI", Font.BOLD, 16));
        String basHarf = ad.substring(0, 1).toUpperCase();
        g2.drawString(basHarf, cx - 6, cy + 6);
    }
}
}




