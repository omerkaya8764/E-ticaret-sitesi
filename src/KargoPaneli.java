import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class KargoPaneli extends JFrame {

    private SiparisKuyrugu siparisKuyrugu;
    private JLabel lblBekleyenSayi;
    private JLabel lblSiradakiSiparis;
    private DefaultTableModel kuyrukTabloModeli;
    private DefaultTableModel kargoTabloModeli;
    private JTable tblKargo;
    private final YapiDurumPaneli yapiDurumPaneli = new YapiDurumPaneli();

    public KargoPaneli(SiparisKuyrugu siparisKuyrugu) {
        this.siparisKuyrugu = siparisKuyrugu;

        setTitle("İnönü Store - Yönetici & Sevkiyat Paneli");
        setSize(980, 680);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(241, 245, 249));

        // 1. ÜST BİLGİ ÇUBUĞU
        JPanel ustPanel = new JPanel(new BorderLayout(15, 5));
        ustPanel.setBackground(new Color(15, 23, 42));
        ustPanel.setBorder(new EmptyBorder(14, 20, 14, 20));

        lblBekleyenSayi = new JLabel("Bekleyen Sipariş: 0");
        lblBekleyenSayi.setForeground(new Color(249, 115, 22));
        lblBekleyenSayi.setFont(new Font("Segoe UI", Font.BOLD, 16));

        lblSiradakiSiparis = new JLabel("Sıradaki İlk Sipariş (Peek): Kuyruk Boş");
        lblSiradakiSiparis.setForeground(Color.WHITE);
        lblSiradakiSiparis.setFont(new Font("Segoe UI", Font.BOLD, 14));

        ustPanel.add(lblBekleyenSayi, BorderLayout.WEST);
        ustPanel.add(lblSiradakiSiparis, BorderLayout.EAST);
        add(ustPanel, BorderLayout.NORTH);

        // 2. ORTA TABLOLAR (Sol: Bekleyen Kuyruk, Sağ: Kargodakiler)
        JPanel ortaPanel = new JPanel(new GridLayout(1, 2, 14, 0));
        ortaPanel.setOpaque(false);
        ortaPanel.setBorder(new EmptyBorder(10, 15, 10, 15));

        String[] kuyrukSutunlar = {"Sipariş No", "Müşteri", "İçerik", "Tutar", "Durum"};
        kuyrukTabloModeli = new DefaultTableModel(kuyrukSutunlar, 0);
        JTable tblKuyruk = new JTable(kuyrukTabloModeli);
        tblKuyruk.setRowHeight(26);
        JScrollPane scrollKuyruk = new JScrollPane(tblKuyruk);
        scrollKuyruk.setBorder(BorderFactory.createTitledBorder("1. Bekleyen Sipariş Kuyruğu (FIFO)"));

        String[] kargoSutunlar = {"Sipariş No", "Müşteri", "Tutar", "Durum"};
        kargoTabloModeli = new DefaultTableModel(kargoSutunlar, 0);
        tblKargo = new JTable(kargoTabloModeli);
        tblKargo.setRowHeight(26);
        JScrollPane scrollKargo = new JScrollPane(tblKargo);
        scrollKargo.setBorder(BorderFactory.createTitledBorder("2. Sevkiyat & Teslimat Durumu"));

        ortaPanel.add(scrollKuyruk);
        ortaPanel.add(scrollKargo);
        add(ortaPanel, BorderLayout.CENTER);

        // 3. ALT BÖLGE (Canlı Yapı Durumu + Butonlar)
        JPanel altPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 16));
        altPanel.setBackground(new Color(22, 163, 74));

        JButton btnKargola = new JButton("Sıradaki Siparişi Kargola (Dequeue)");
        btnKargola.setBackground(new Color(22, 163, 74));
        btnKargola.setForeground(Color.WHITE);
        btnKargola.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnKargola.setFocusPainted(false);

        JButton btnTeslimEdildi = new JButton("Seçili Siparişi 'Teslim Edildi' Yap");
        btnTeslimEdildi.setBackground(new Color(37, 99, 235));
        btnTeslimEdildi.setForeground(Color.WHITE);
        btnTeslimEdildi.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnTeslimEdildi.setFocusPainted(false);

        altPanel.add(btnKargola);
        altPanel.add(btnTeslimEdildi);

        yapiDurumPaneli.setPreferredSize(new Dimension(0, 155));

        JPanel guneyKapsayici = new JPanel(new BorderLayout());
        guneyKapsayici.add(yapiDurumPaneli, BorderLayout.CENTER);
        guneyKapsayici.add(altPanel, BorderLayout.SOUTH);
        add(guneyKapsayici, BorderLayout.SOUTH);

        // BUTON TIKLAMA OLAYLARI
        btnKargola.addActionListener(e -> {
            Siparis kargolanan = siparisKuyrugu.dequeue();
            if (kargolanan != null) {
                JOptionPane.showMessageDialog(this,
                        "#" + kargolanan.siparisNo + " nolu sipariş (" + kargolanan.musteriAdSoyad + ") kargoya verildi!");
                tablolariGuncelle();
            } else {
                JOptionPane.showMessageDialog(this, "Kuyrukta bekleyen sipariş bulunmuyor!", "Bilgi", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnTeslimEdildi.addActionListener(e -> {
            int seciliSatir = tblKargo.getSelectedRow();
            if (seciliSatir == -1) {
                JOptionPane.showMessageDialog(this, "Lütfen sağ tablodan 'Kargoda' olan bir sipariş seçin!");
                return;
            }
            int siparisNo = (int) kargoTabloModeli.getValueAt(seciliSatir, 0);
            if (siparisKuyrugu.teslimEdildiYap(siparisNo)) {
                tablolariGuncelle();
            } else {
                JOptionPane.showMessageDialog(this, "Bu sipariş zaten teslim edilmiş.");
            }
        });

        tablolariGuncelle();
    }

    public void tablolariGuncelle() {
        lblBekleyenSayi.setText("Bekleyen Sipariş: " + siparisKuyrugu.size());
        Siparis siradaki = siparisKuyrugu.peek();
        if (siradaki != null) {
            lblSiradakiSiparis.setText("Sıradaki İlk Sipariş (Peek): #" + siradaki.siparisNo + " - " + siradaki.musteriAdSoyad + " (" + String.format("%.2f TL", siradaki.toplamTutar) + ")");
        } else {
            lblSiradakiSiparis.setText("Sıradaki İlk Sipariş (Peek): Bekleyen sipariş yok");
        }

        kuyrukTabloModeli.setRowCount(0);
        for (Siparis s : siparisKuyrugu.bekleyenSiparisleriGetir()) {
            kuyrukTabloModeli.addRow(new Object[]{
                    s.siparisNo, s.musteriAdSoyad, s.urunOzeti, String.format("%.2f TL", s.toplamTutar), s.durum
            });
        }

        kargoTabloModeli.setRowCount(0);
        for (Siparis s : siparisKuyrugu.kargodakiSiparisleriGetir()) {
            kargoTabloModeli.addRow(new Object[]{
                    s.siparisNo, s.musteriAdSoyad, String.format("%.2f TL", s.toplamTutar), s.durum
            });
        }

        yapiDurumPaneli.yenile(siparisKuyrugu.kuyrukOzetiGetir(), List.of());
    }
}
