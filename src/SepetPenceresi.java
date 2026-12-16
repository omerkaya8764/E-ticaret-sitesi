 import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SepetPenceresi extends JFrame {

    private İslemYigini islemGecmisi;// yazdığım Custom Stack sınıfı
    private UrunLinkedList sepet;
    private SiparisKuyrugu siparisKuyrugu;
    private Musteri musteri;
    private JTable tablo;
    private DefaultTableModel tabloModeli;
    private JLabel lblToplamTutar;
    private double toplamTutar = 0.0;


    public SepetPenceresi(UrunLinkedList sepet, İslemYigini islemGecmisi, SiparisKuyrugu siparisKuyrugu, Musteri musteri) {
        this.sepet = sepet;
        this.islemGecmisi = islemGecmisi;
        this.siparisKuyrugu = siparisKuyrugu;
        this.musteri = musteri;

        setTitle("Inonu Universitesi - Veri Yapilari Müşteri Sepeti");
        setSize(700, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Canlı Sepet Tablosu (GUI Tasarımı)
        String[] sutunlar = {"Ürün Kodu", "Ürün Adı", "Birim Fiyat"};
        tabloModeli = new DefaultTableModel(sutunlar, 0);
        tablo = new JTable(tabloModeli);
        add(new JScrollPane(tablo), BorderLayout.CENTER);
        sepet.tabloyaAktar(tabloModeli);
        toplamTutar = sepet.toplamTutarHesapla();

        // Butonlar Paneli
        JPanel altPanel = new JPanel();
        altPanel.setLayout(new FlowLayout());


        JButton btnGeriAl = new JButton("Son İşlemi Geri Al(Undo)");
        JButton btnSepetiBosalt = new JButton("Sepeti Boşalt");
        JButton btnSiparisiOnayla = new JButton("Siparişi Onayla");

        lblToplamTutar = new JLabel("Toplam Tutar:" + String.format("%.2f", toplamTutar) + "TL");


        altPanel.add(btnGeriAl);
        altPanel.add(btnSepetiBosalt);
        altPanel.add(btnSiparisiOnayla);
        altPanel.add(lblToplamTutar);

        add(altPanel, BorderLayout.SOUTH);

        // Buton Aksiyonları ve Stack(Yığın) Bağlantıları



        // 2.Geri Al Butonu (Undo) -> pop() çağrısı
        btnGeriAl.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!islemGecmisi.isEmpty()) {
                    // Yığından çıkar (Custom Stack pop metodu)
                    Urun cikarilanUrun = islemGecmisi.pop();
                    sepet.urunSil(cikarilanUrun.id);

                    //Tablodan son satırı sil
                    tabloModeli.removeRow(tabloModeli.getRowCount() - 1);
                    toplamTutar -= cikarilanUrun.getFiyat();
                    lblToplamTutar.setText("Toplam Tutar: " + String.format("%.2f", toplamTutar) + " TL");

                    JOptionPane.showMessageDialog(null, "Geri alınan ürün: " + cikarilanUrun.getAd());
                } else {
                    JOptionPane.showMessageDialog(null, "Sepette geri alınacak ürün kalmadı!", "Uyarı", JOptionPane.WARNING_MESSAGE);
                }
            }

        });

        // 3.Sepeti Boşalt Butonu -> clear() çağrısı
        btnSepetiBosalt.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                islemGecmisi.clear();
                sepet.temizle();
                tabloModeli.setRowCount(0);
                toplamTutar = 0.0;
                lblToplamTutar.setText("Toplam Tutar: 0.00 TL");
                JOptionPane.showMessageDialog(null, "Sepet sıfırlandı.");

            }
        });

        // 4. Siparişi Onayla Butonu -> Order paketine aktarım
        btnSiparisiOnayla.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (islemGecmisi.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Sepet boşken sipariş onaylanamaz!", "Hata", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (!sepet.stokKontrolEt()) {
                    JOptionPane.showMessageDialog(null, "Sepetteki ürünlerden birinin stoğu tükendi!", "Stok Hatası", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (musteri.bakiye < toplamTutar) {
                    JOptionPane.showMessageDialog(null, " Yetersiz Bakiye! Mevcut Bakiye:" + musteri.bakiye + "TL", "Bakiye Hatası", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                // BAKIYE STOKTAN DUSULUR

                musteri.bakiye -= toplamTutar;
                sepet.stoklariDus();

                // 4. KUYRUGA EKLENİR VE MESAJ GOSTERİLİR

                Siparis yeniSiparis = new Siparis(musteri.ad + " " + musteri.soyad, islemGecmisi.size() + " adet ürün ", toplamTutar);
                siparisKuyrugu.enqueue(yeniSiparis);
                for (Window w : Window.getWindows()) {
                    if (w instanceof KargoPaneli kp) {
                        kp.tablolariGuncelle();
                    }
                }

                


                JOptionPane.showMessageDialog(null, "Sipariş onaylandı! \n Kalan Bakiye: " + String.format("%.2f", musteri.bakiye) + "TL");

                // EN SON SEPET TEMİZLEME
                islemGecmisi.clear();
                sepet.temizle();
                tabloModeli.setRowCount(0);
                toplamTutar = 0.0;
                lblToplamTutar.setText("Toplam Tutar : 0.00 TL");
            }
            });







    }


}