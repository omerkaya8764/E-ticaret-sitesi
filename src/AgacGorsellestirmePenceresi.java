import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class AgacGorsellestirmePenceresi extends JDialog {

    private final AgacDugumAdaptor kok;
    private Double minFiyat = null;
    private Double maxFiyat = null;
    private AgacDugumAdaptor seciliDugum = null;
    private double zoom = 1.0;
    private JLabel detayLabel;

    public AgacGorsellestirmePenceresi(Window owner, AgacDugumAdaptor kok) {
        super(owner, "UrunAgaci — Canlı İkili Arama Ağacı (BST)", ModalityType.APPLICATION_MODAL);
        this.kok = kok;

        setSize(1050, 680);
        setLocationRelativeTo(owner);
        getContentPane().setBackground(ModernTema.ARKA_PLAN);
        setLayout(new BorderLayout(0, 10));

        add(ustPanelOlustur(), BorderLayout.NORTH);

        AgacTuvalPanel tuval = new AgacTuvalPanel();
        JScrollPane scrollPane = new JScrollPane(tuval);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(ModernTema.TUVAL_ARKA);
        add(scrollPane, BorderLayout.CENTER);

        add(altBilgiPaneliOlustur(), BorderLayout.SOUTH);
        ModernTema.escKapat(this);
    }

    private JPanel ustPanelOlustur() {
        JPanel panel = new JPanel(new BorderLayout(10, 8));
        panel.setBackground(ModernTema.KART_ARKA);
        panel.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        int dugumSayisi = dugumSayisiHesapla(kok);
        int yukseklik = yukseklikHesapla(kok);
        double[] minMax = minMaxFiyatBul(kok);

        JLabel baslik = new JLabel("FiyatBST Görselleştirme");
        baslik.setForeground(Color.WHITE);
        baslik.setFont(new Font("SansSerif", Font.BOLD, 16));

        JLabel istatistik = new JLabel(String.format(
                "Düğüm: %d  •  Yükseklik: %d  •  En Ucuz: %.0f ₺  •  En Pahalı: %.0f ₺",
                dugumSayisi, yukseklik, minMax[0], minMax[1]
        ));
        istatistik.setForeground(ModernTema.VURGU_TURKUAZ);
        istatistik.setFont(new Font("SansSerif", Font.PLAIN, 12));

        JPanel solBilgi = new JPanel();
        solBilgi.setOpaque(false);
        solBilgi.setLayout(new BoxLayout(solBilgi, BoxLayout.Y_AXIS));
        solBilgi.add(baslik);
        solBilgi.add(Box.createVerticalStrut(3));
        solBilgi.add(istatistik);

        JTextField minAlan = ModernTema.yuvarlakMetinKutusu("Min ₺", 75);
        JTextField maxAlan = ModernTema.yuvarlakMetinKutusu("Max ₺", 75);
        JButton vurgulaBtn = ModernTema.vurguButonu("Vurgula");
        JButton temizleBtn = ModernTema.ikincilButonu("Temizle");
        JButton zoomAzalt = ModernTema.ikincilButonu("-");
        JButton zoomArtir = ModernTema.ikincilButonu("+");

        JPanel sagKontrol = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        sagKontrol.setOpaque(false);
        sagKontrol.add(minAlan);
        sagKontrol.add(maxAlan);
        sagKontrol.add(vurgulaBtn);
        sagKontrol.add(temizleBtn);
        sagKontrol.add(zoomAzalt);
        sagKontrol.add(zoomArtir);

        vurgulaBtn.addActionListener(e -> {
            minFiyat = parseFiyat(minAlan.getText());
            maxFiyat = parseFiyat(maxAlan.getText());
            repaint();
        });

        temizleBtn.addActionListener(e -> {
            minFiyat = null;
            maxFiyat = null;
            minAlan.setText("");
            maxAlan.setText("");
            repaint();
        });

        zoomAzalt.addActionListener(e -> {
            zoom = Math.max(0.6, zoom - 0.15);
            repaint();
        });

        zoomArtir.addActionListener(e -> {
            zoom = Math.min(1.6, zoom + 0.15);
            repaint();
        });

        panel.add(solBilgi, BorderLayout.WEST);
        panel.add(sagKontrol, BorderLayout.EAST);
        return panel;
    }

    private JPanel altBilgiPaneliOlustur() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernTema.KART_ARKA);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));

        JLabel lejand = new JLabel("● Kök   ● Sol (<)   ● Sağ (>)   ● Aralıkta");
        lejand.setForeground(ModernTema.YUMUSAK_YAZI);
        lejand.setFont(new Font("SansSerif", Font.PLAIN, 12));

        detayLabel = new JLabel("Detay için bir düğüme tıklayın");
        detayLabel.setForeground(Color.WHITE);
        detayLabel.setFont(new Font("SansSerif", Font.BOLD, 12));

        panel.add(lejand, BorderLayout.WEST);
        panel.add(detayLabel, BorderLayout.EAST);
        return panel;
    }

    private Double parseFiyat(String text) {
        try {
            String temiz = text.trim().replace(",", ".");
            return temiz.isEmpty() ? null : Double.parseDouble(temiz);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private int dugumSayisiHesapla(AgacDugumAdaptor d) {
        if (d == null) return 0;
        return 1 + dugumSayisiHesapla(d.sol) + dugumSayisiHesapla(d.sag);
    }

    private int yukseklikHesapla(AgacDugumAdaptor d) {
        if (d == null) return 0;
        return 1 + Math.max(yukseklikHesapla(d.sol), yukseklikHesapla(d.sag));
    }

    private double[] minMaxFiyatBul(AgacDugumAdaptor d) {
        if (d == null) return new double[]{0, 0};
        AgacDugumAdaptor solEnKucuk = d;
        while (solEnKucuk.sol != null) solEnKucuk = solEnKucuk.sol;

        AgacDugumAdaptor sagEnBuyuk = d;
        while (sagEnBuyuk.sag != null) sagEnBuyuk = sagEnBuyuk.sag;

        return new double[]{solEnKucuk.fiyat, sagEnBuyuk.fiyat};
    }

    private boolean araliktaMi(double fiyat) {
        if (minFiyat == null && maxFiyat == null) return false;
        boolean minOk = (minFiyat == null) || (fiyat >= minFiyat);
        boolean maxOk = (maxFiyat == null) || (fiyat <= maxFiyat);
        return minOk && maxOk;
    }

    private class AgacTuvalPanel extends JPanel {
        private final Map<AgacDugumAdaptor, Point> koordinatlar = new IdentityHashMap<>();

        AgacTuvalPanel() {
            setPreferredSize(new Dimension(1400, 820));
            setBackground(ModernTema.TUVAL_ARKA);

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    int r = (int) (28 * zoom);
                    for (Map.Entry<AgacDugumAdaptor, Point> entry : koordinatlar.entrySet()) {
                        Point p = entry.getValue();
                        if (p.distance(e.getPoint()) <= r) {
                            seciliDugum = entry.getKey();
                            if (detayLabel != null) {
                                detayLabel.setText(String.format("Seçili: %s — %.0f ₺ (Stok: %d)",
                                        seciliDugum.ad, seciliDugum.fiyat, seciliDugum.stok));
                            }
                            repaint();
                            return;
                        }
                    }
                }
            });
        }

        private void konumHesapla(AgacDugumAdaptor d, int x, int y, int yatayAralik, int dikeyAralik) {
            if (d == null) return;
            koordinatlar.put(d, new Point(x, y));
            int yeniAralik = Math.max(48, yatayAralik / 2);
            if (d.sol != null) {
                konumHesapla(d.sol, x - yatayAralik, y + dikeyAralik, yeniAralik, dikeyAralik);
            }
            if (d.sag != null) {
                konumHesapla(d.sag, x + yatayAralik, y + dikeyAralik, yeniAralik, dikeyAralik);
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            koordinatlar.clear();
            if (kok == null) {
                g2.setColor(ModernTema.YUMUSAK_YAZI);
                g2.drawString("Ağaçta görüntülenecek ürün bulunamadı.", 40, 60);
                g2.dispose();
                return;
            }

            int dikeyAralik = (int) (95 * zoom);
            int ilkYatayAralik = (int) (260 * zoom);
            int merkezX = (int) (getWidth() / 2.0);
            int baslangicY = (int) (65 * zoom);

            konumHesapla(kok, merkezX, baslangicY, ilkYatayAralik, dikeyAralik);

            g2.setStroke(new BasicStroke(2.0f));
            for (Map.Entry<AgacDugumAdaptor, Point> entry : koordinatlar.entrySet()) {
                AgacDugumAdaptor d = entry.getKey();
                Point p = entry.getValue();
                if (d.sol != null && koordinatlar.containsKey(d.sol)) {
                    Point sp = koordinatlar.get(d.sol);
                    g2.setColor(new Color(56, 189, 248));
                    g2.drawLine(p.x, p.y, sp.x, sp.y);
                }
                if (d.sag != null && koordinatlar.containsKey(d.sag)) {
                    Point sg = koordinatlar.get(d.sag);
                    g2.setColor(new Color(251, 146, 60));
                    g2.drawLine(p.x, p.y, sg.x, sg.y);
                }
            }

            int cap = (int) (56 * zoom);
            int yaricap = cap / 2;
            g2.setFont(new Font("SansSerif", Font.BOLD, Math.max(10, (int) (11 * zoom))));

            for (Map.Entry<AgacDugumAdaptor, Point> entry : koordinatlar.entrySet()) {
                AgacDugumAdaptor d = entry.getKey();
                Point p = entry.getValue();

                Color dolgu;
                if (d == seciliDugum) {
                    dolgu = new Color(250, 204, 21);
                } else if (araliktaMi(d.fiyat)) {
                    dolgu = new Color(34, 197, 94);
                } else if (d == kok) {
                    dolgu = new Color(168, 85, 247);
                } else {
                    dolgu = new Color(30, 64, 175);
                }

                g2.setColor(dolgu);
                g2.fillOval(p.x - yaricap, p.y - yaricap, cap, cap);

                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(d == seciliDugum ? 3.0f : 1.5f));
                g2.drawOval(p.x - yaricap, p.y - yaricap, cap, cap);

                String etiket = String.format("%.0f₺", d.fiyat);
                FontMetrics fm = g2.getFontMetrics();
                int tx = p.x - fm.stringWidth(etiket) / 2;
                int ty = p.y + fm.getAscent() / 2 - 1;
                g2.drawString(etiket, tx, ty);
            }

            g2.dispose();
        }
    }

    public static class AgacDugumAdaptor {
        public final String ad;
        public final double fiyat;
        public final int stok;
        public AgacDugumAdaptor sol;
        public AgacDugumAdaptor sag;

        public AgacDugumAdaptor(String ad, double fiyat, int stok) {
            this.ad = ad;
            this.fiyat = fiyat;
            this.stok = stok;
        }
    }
}
