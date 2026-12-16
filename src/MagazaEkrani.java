import javax.swing.*;
import java.awt.*;
import javax.swing.border.*;
import java.util.Locale;



public class MagazaEkrani extends JFrame {


    UrunAgaci agac = new UrunAgaci();

    UrunLinkedList sepet = new UrunLinkedList();
    İslemYigini islemGecmisi = new İslemYigini();
    SiparisKuyrugu siparisKuyrugu = new SiparisKuyrugu();
    Musteri aktifMusteri;
    JPanel kartPanel;
    JLabel lblBakiye, lblSepetSayi, lblDurum;
    private final YapiDurumPaneli yapiDurumPaneli = new YapiDurumPaneli();


    public MagazaEkrani(Musteri musteri) {
        this.aktifMusteri = musteri;

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ignored) {
        } // modern SWİNG THEME


        agac.urunEkle(new Urun(105, "Laptop", "Elektronik", 30000, 10));
        agac.urunEkle(new Urun(102, "Klavye", "Aksesuar", 1500, 25));
        agac.urunEkle(new Urun(108, "Mouse", "Aksesuar", 800, 30));
        agac.urunEkle(new Urun(132, "iPhone 15 Pro", "Telefon", 64000, 7));
        agac.urunEkle(new Urun(118, "Samsung Galaxy S24", "Telefon", 48000, 11));
        agac.urunEkle(new Urun(145, "PlayStation 5 Slim", "Oyun Konsolu", 24500, 6));
        agac.urunEkle(new Urun(114, "Xbox Series X", "Oyun Konsolu", 23000, 9));
        agac.urunEkle(new Urun(126, "iPad Air M2", "Tablet", 26000, 14));
        agac.urunEkle(new Urun(139, "RTX 4070 Ekran Kartı", "Donanım", 27500, 5));
        agac.urunEkle(new Urun(121, "Ryzen 7 7800X3D İşlemci", "Donanım", 14800, 8));
        agac.urunEkle(new Urun(148, "32GB DDR5 RAM Kit", "Donanım", 4600, 19));
        agac.urunEkle(new Urun(116, "2TB M.2 NVMe SSD", "Depolama", 5200, 16));
        agac.urunEkle(new Urun(129, "850W Modüler Güç Kaynağı", "Donanım", 4900, 10));
        agac.urunEkle(new Urun(142, "Sıvı Soğutucu 360mm", "Donanım", 5400, 7));
        agac.urunEkle(new Urun(113, "RGB Oyuncu Kasası", "Donanım", 3800, 12));
        agac.urunEkle(new Urun(135, "32\" 4K Curved Monitör", "Ekran", 13500, 6));
        agac.urunEkle(new Urun(123, "AirPods Pro 2", "Ses", 8900, 18));
        agac.urunEkle(new Urun(150, "JBL Bluetooth Hoparlör", "Ses", 3400, 21));
        agac.urunEkle(new Urun(119, "Stüdyo Kondenser Mikrofon", "Ses", 3100, 13));
        agac.urunEkle(new Urun(137, "Direksiyon Seti G29", "Oyun Ekipmanı", 12800, 4));
        agac.urunEkle(new Urun(124, "DualSense Oyun Kolu", "Oyun Ekipmanı", 3200, 24));
        agac.urunEkle(new Urun(146, "4K Aksiyon Kamerası", "Kamera", 11500, 8));
        agac.urunEkle(new Urun(115, "Ring Light Yayın Işığı", "Aksesuar", 850, 28));
        agac.urunEkle(new Urun(131, "100W GaN Hızlı Şarj Adaptörü", "Aksesuar", 1450, 32));
        agac.urunEkle(new Urun(140, "20000mAh Powerbank", "Aksesuar", 1650, 27));
        agac.urunEkle(new Urun(117, "Wi-Fi 6 Gaming Router", "Ağ", 3900, 9));
        agac.urunEkle(new Urun(128, "Mesh Wi-Fi Sistemi", "Ağ", 4700, 7));
        agac.urunEkle(new Urun(144, "Akıllı Robot Süpürge", "Ev Elektroniği", 14200, 6));
        agac.urunEkle(new Urun(120, "Espresso Kahve Makinesi", "Ev Elektroniği", 9800, 5));
        agac.urunEkle(new Urun(134, "Hava Temizleyici Pro", "Ev Elektroniği", 6200, 11));
        agac.urunEkle(new Urun(149, "Akıllı LED Şerit 5m", "Aydınlatma", 650, 40));
        agac.urunEkle(new Urun(122, "Masaüstü Monitör Lambası", "Aydınlatma", 1250, 17));
        agac.urunEkle(new Urun(138, "Elektrikli Yükseklik Ayarlı Masa", "Mobilya", 11200, 3));
        agac.urunEkle(new Urun(125, "Ergonomik Çalışma Koltuğu", "Mobilya", 6800, 7));
        agac.urunEkle(new Urun(147, "XXL Oyuncu Mousepad", "Aksesuar", 450, 50));
        agac.urunEkle(new Urun(127, "Alüminyum Laptop Standı", "Aksesuar", 750, 35));
        agac.urunEkle(new Urun(136, "Thunderbolt 4 Dock İstasyonu", "Aksesuar", 5800, 8));
        agac.urunEkle(new Urun(141, "Harici 4TB Taşınabilir Disk", "Depolama", 4100, 15));
        agac.urunEkle(new Urun(130, "SD Kart Okuyucu USB 3.2", "Aksesuar", 380, 45));
        agac.urunEkle(new Urun(143, "Akıllı Bileklik Band 8", "Giyilebilir", 1300, 26));
        agac.urunEkle(new Urun(133, "VR Sanal Gerçeklik Gözlüğü", "Oyun Konsolu", 19500, 5));
        agac.urunEkle(new Urun(151, "Lazer Renkli Yazıcı", "Ofis", 8400, 6));
        agac.urunEkle(new Urun(152, "Grafik Çizim Tableti", "Tasarım", 3600, 12));

// BU KISIM BİRAZ HAMALLIK OLDUGU İCİN COPY PASTE YAPTIM LÜTFEN KUSURUMA BAKMAYIN AMA MANTIK TEK SATIR SONRASI AYNI

        setTitle("İnönü Store - Online Mağaza");
        setSize(1240, 780);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(241, 245, 249));

        // 1. ÜST NAVBAR
        JPanel navbar = new JPanel(new BorderLayout(15, 0));
        navbar.setBackground(new Color(15, 23, 42));
        navbar.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel lblLogo = new JLabel("<html><b style='color:#F97316;font-size:16px;'>İNÖNÜ</b> <b style='color:white;font-size:16px;'>STORE</b></html>");

        JPanel aramaPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        aramaPanel.setOpaque(false);
        JTextField txtAra = new JTextField(22);
        JButton btnAra = stilButon("Ağaçta Ara (BST)", new Color(37, 99, 235));
        JButton btnTumunuGoster = stilButon("Tümü", new Color(71, 85, 105));
        aramaPanel.add(txtAra);
        aramaPanel.add(btnAra);
        aramaPanel.add(btnTumunuGoster);

        JPanel sagBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        sagBar.setOpaque(false);
        JLabel lblMusteri = new JLabel("Müşteri: " + aktifMusteri.ad + " " + aktifMusteri.soyad);
        lblMusteri.setForeground(new Color(226, 232, 240));
        lblMusteri.setFont(new Font("Segoe UI", Font.BOLD, 12));

        lblBakiye = new JLabel("Bakiye: " + String.format("%.2f TL", aktifMusteri.bakiye));
        lblBakiye.setOpaque(true);
        lblBakiye.setBackground(new Color(22, 163, 74));
        lblBakiye.setForeground(Color.WHITE);
        lblBakiye.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblBakiye.setBorder(new EmptyBorder(6, 10, 6, 10));

        JButton btnSiparisler = stilButon("Siparişler (Queue)", new Color(124, 58, 237));
        JButton btnGeriAl = stilButon("Geri Al (Stack)", new Color(220, 38, 38));
        JButton btnSepet = stilButon("Sepetim", new Color(234, 88, 12));
        lblSepetSayi = new JLabel("0");
        lblSepetSayi.setOpaque(true);
        lblSepetSayi.setBackground(Color.RED);
        lblSepetSayi.setForeground(Color.WHITE);
        lblSepetSayi.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblSepetSayi.setBorder(new EmptyBorder(3, 7, 3, 7));

        sagBar.add(lblMusteri);
        sagBar.add(lblBakiye);
        sagBar.add(btnSiparisler);
        sagBar.add(btnGeriAl);
        sagBar.add(btnSepet);
        sagBar.add(lblSepetSayi);
        JButton btnAgacGor = ModernTema.vurguButonu("Ağacı Gör");
        sagBar.add(btnAgacGor);

        navbar.add(lblLogo, BorderLayout.WEST);
        navbar.add(aramaPanel, BorderLayout.CENTER);
        navbar.add(sagBar, BorderLayout.EAST);

        // KATEGORİ ÇUBUĞU
        JPanel kategoriBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 6));
        kategoriBar.setBackground(new Color(30, 41, 59));
        String[] kategoriler = {"Tümü", "Telefon", "Bilgisayar", "Oyun Konsolu", "Donanım", "Aksesuar", "Ses", "Ekran", "Giyilebilir", "Ev Elektroniği"};
        for (String kat : kategoriler) {
            JButton btnKat = new JButton(kat);
            btnKat.setFocusPainted(false);
            btnKat.setBorderPainted(false);
            btnKat.setContentAreaFilled(false);
            btnKat.setForeground(new Color(203, 213, 225));
            btnKat.setFont(new Font("Segoe UI", Font.BOLD, 12));
            btnKat.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnKat.addActionListener(e -> vitriniDoldur(kat, ""));
            kategoriBar.add(btnKat);
        }

        JPanel ustContainer = new JPanel(new BorderLayout());
        ustContainer.add(navbar, BorderLayout.NORTH);
        ustContainer.add(kategoriBar, BorderLayout.SOUTH);
        add(ustContainer, BorderLayout.NORTH);

        // 2. ORTA VİTRİN (4 Sütunlu Resimli Kartlar)
        kartPanel = new JPanel(new GridLayout(0, 4, 16, 16));
        kartPanel.setBackground(new Color(241, 245, 249));
        kartPanel.setBorder(new EmptyBorder(18, 22, 18, 22));
        vitriniDoldur("Tümü", "");

        JScrollPane scroll = new JScrollPane(kartPanel);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        add(scroll, BorderLayout.CENTER);

        // 3. ALT DURUM ÇUBUĞU
        JPanel altBar = new JPanel(new BorderLayout());
        altBar.setBackground(new Color(15, 23, 42));
        altBar.setBorder(new EmptyBorder(8, 20, 8, 20));
        lblDurum = new JLabel("[BST] " + agac.dugumSayisi() + " ürün  •  [Stack] Hazır  •  [Queue] Bekleyen sipariş: 0");
        lblDurum.setForeground(new Color(148, 163, 184));
        lblDurum.setFont(new Font("Consolas", Font.PLAIN, 12));
        altBar.add(lblDurum, BorderLayout.WEST);

        yapiDurumPaneli.setPreferredSize(new Dimension(0, 150));
        JPanel altKapsayici = new JPanel(new BorderLayout());
        altKapsayici.add(yapiDurumPaneli, BorderLayout.CENTER);
        altKapsayici.add(altBar, BorderLayout.SOUTH);
        add(altKapsayici, BorderLayout.SOUTH);

        // BUTON OLAYLARI
        btnAra.addActionListener(e -> {
            String aranan = txtAra.getText().trim();
            if (aranan.isEmpty()) {
                vitriniDoldur("Tümü", "");
                return;
            }
            try {
                int id = Integer.parseInt(aranan);
                Urun bulunan = agac.urunAra(id);
                if (bulunan != null) {
                    vitriniDoldur("ID_TEK", String.valueOf(id));
                    lblDurum.setText("[BST Arama] ID #" + id + " bulundu: " + bulunan.ad + " (" + bulunan.fiyat + " TL)");
                } else {
                    JOptionPane.showMessageDialog(this, "ID #" + id + " ağaçta bulunamadı!");
                }
            } catch (NumberFormatException ex) {
                vitriniDoldur("Tümü", aranan);
                lblDurum.setText("[Filtre] '" + aranan + "' için sonuçlar listelendi.");
            }
        });

        btnTumunuGoster.addActionListener(e -> {
            txtAra.setText("");
            vitriniDoldur("Tümü", "");
        });

        btnGeriAl.addActionListener(e -> {
            Urun geri = islemGecmisi.pop();
            if (geri != null) {
                sepet.urunSil(geri.id);
                ustBilgileriGuncelle();
                lblDurum.setText("[Stack POP] Geri alındı: " + geri.ad);
            } else {
                JOptionPane.showMessageDialog(this, "Geri alınacak işlem yok!");
            }
        });

        btnSepet.addActionListener(e -> {
            SepetPenceresi sp = new SepetPenceresi(sepet, islemGecmisi, siparisKuyrugu, aktifMusteri);
            sp.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent windowEvent) {
                    ustBilgileriGuncelle();
                    vitriniDoldur("Tümü", "");
                }
            });
            sp.setVisible(true);
        });

        btnSiparisler.addActionListener(e -> new KargoPaneli(siparisKuyrugu).setVisible(true));
        btnAgacGor.addActionListener(e -> {
            AgacGorsellestirmePenceresi.AgacDugumAdaptor kokAdaptoru = adaptoreCevir(agac.kok);
            new AgacGorsellestirmePenceresi(this, kokAdaptoru).setVisible(true);
        });

    }

    private void vitriniDoldur(String kategoriFiltre, String aramaMetni) {
        kartPanel.removeAll();
        for (Urun u : agac.tumUrunleriDiziyeAktar()) {
            if (kategoriFiltre.equals("ID_TEK")) {
                if (u.id != Integer.parseInt(aramaMetni)) continue;
            } else {
                if (!kategoriFiltre.equals("Tümü") && !u.kategori.equalsIgnoreCase(kategoriFiltre)) continue;
                if (!aramaMetni.isEmpty() && !u.ad.toLowerCase(Locale.ROOT).contains(aramaMetni.toLowerCase(Locale.ROOT))) continue;
            }
            kartPanel.add(urunKartiOlustur(u));
        }
        kartPanel.revalidate();
        kartPanel.repaint();
    }

    private JPanel urunKartiOlustur(Urun u) {
        JPanel kart = new JPanel(new BorderLayout(0, 6));
        kart.setBackground(Color.WHITE);
        kart.setBorder(new CompoundBorder(new LineBorder(new Color(226, 232, 240), 1, true), new EmptyBorder(10, 12, 12, 12)));

        JPanel kartUst = new JPanel(new BorderLayout());
        kartUst.setOpaque(false);
        JLabel lblKat = new JLabel(u.kategori.toUpperCase(Locale.ROOT));
        lblKat.setOpaque(true);
        lblKat.setBackground(new Color(37, 99, 235));
        lblKat.setForeground(Color.WHITE);
        lblKat.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lblKat.setBorder(new EmptyBorder(3, 8, 3, 8));

        JLabel lblId = new JLabel("#" + u.id);
        lblId.setForeground(new Color(148, 163, 184));
        lblId.setFont(new Font("Segoe UI", Font.BOLD, 11));

        kartUst.add(lblKat, BorderLayout.WEST);
        kartUst.add(lblId, BorderLayout.EAST);

        UrunGorselCizici gorsel = new UrunGorselCizici(u.ad, u.kategori);

        JPanel kartAlt = new JPanel(new GridLayout(4, 1, 0, 3));
        kartAlt.setOpaque(false);

        JLabel lblAd = new JLabel(u.ad);
        lblAd.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblAd.setForeground(new Color(15, 23, 42));

        JLabel lblStok = new JLabel("Stok: " + u.stok + " adet");
        lblStok.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblStok.setForeground(u.stok > 0 ? new Color(100, 116, 139) : Color.RED);

        JLabel lblFiyat = new JLabel(String.format("%,.2f TL", u.fiyat));
        lblFiyat.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblFiyat.setForeground(new Color(234, 88, 12));

        JButton btnEkle = stilButon("Sepete Ekle", new Color(249, 115, 22));
        btnEkle.addActionListener(e -> {
            if (u.stok > 0) {
                sepet.addLast(u);
                islemGecmisi.push(u);
                ustBilgileriGuncelle();
                lblDurum.setText("[LinkedList + Stack] " + u.ad + " sepete eklendi  •  Sepet Toplamı: " + String.format("%,.2f TL", sepet.toplamTutarHesapla()));
            } else {
                JOptionPane.showMessageDialog(this, u.ad + " stoğu tükendi!");
            }
        });

        kartAlt.add(lblAd);
        kartAlt.add(lblStok);
        kartAlt.add(lblFiyat);
        kartAlt.add(btnEkle);

        kart.add(kartUst, BorderLayout.NORTH);
        kart.add(gorsel, BorderLayout.CENTER);
        kart.add(kartAlt, BorderLayout.SOUTH);
        return kart;
    }

    private void ustBilgileriGuncelle() {
        lblBakiye.setText("Bakiye: " + String.format("%.2f TL", aktifMusteri.bakiye));
        lblSepetSayi.setText(String.valueOf(islemGecmisi.size()));
        lblDurum.setText("[BST] " + agac.dugumSayisi() + " ürün  •  [Stack] Sepetteki ürün: " + islemGecmisi.size() + "  •  [Queue] Bekleyen sipariş: " + siparisKuyrugu.size());
        yapiDurumPaneli.yenile(siparisKuyrugu.kuyrukOzetiGetir(), islemGecmisi.yiginOzetiGetir());
        // --- YENİ GELEN BİTİŞ ---
    }


    private JButton stilButon(String metin, Color renk) {
        JButton btn = new JButton(metin);
        btn.setBackground(renk);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
private AgacGorsellestirmePenceresi.AgacDugumAdaptor adaptoreCevir(UrunAgaci.Dugum dugum) {
    if (dugum == null) return null;
    AgacGorsellestirmePenceresi.AgacDugumAdaptor kopya =
            new AgacGorsellestirmePenceresi.AgacDugumAdaptor(
                    dugum.urun.getAd(), dugum.urun.getFiyat(), dugum.urun.stok);
    kopya.sol = adaptoreCevir(dugum.sol);
    kopya.sag = adaptoreCevir(dugum.sag);
    return kopya;
}
// --- YENİ GELEN BİTİŞ ---

}



