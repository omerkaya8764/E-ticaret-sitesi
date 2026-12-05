import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SepetPenceresi extends JFrame {

    private SepetYigini sepetYigini; // yazdığım Custom Stack sınıfı
    private JTable tablo;
    private DefaultTableModel tabloModeli;
    private JLabel lblToplamTutar; 
    private double toplamTutar = 0.0;

    public SepetPenceresi() {
        sepetYigini = new SepetYigini();

        setTitle("Inonu Universitesi - Veri Yapilari Müşteri Sepeti");
        setSize(700, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Canlı Sepet Tablosu (GUI Tasarımı)
        String[] sutunlar = {"Ürün Kodu" , "Ürün Adı", "Birim Fiyat"};
        tabloModeli = new DefaultTableModel(sutunlar, 0);
        tablo = new JTable(tabloModeli);
        add(new JScrollPane(tablo), BorderLayout.CENTER);

        // Butonlar Paneli
        JPanel altPanel = new JPanel();
        altPanel.setLayout(new FlowLayout());

        JButton btnUrunEkle = new JButton("Ürün Ekle");
        JButton btnGeriAl = new JButton("Son İşlemi Geri Al(Undo)");
        JButton btnSepetiBosalt = new JButton("Sepeti Boşalt");
        JButton btnSiparisiOnayla = new JButton("Siparişi Onayla");

        lblToplamTutar = new JLabel("Toplam Tutar: 0.00 TL");

        altPanel.add(btnUrunEkle);
        altPanel.add(btnGeriAl);
        altPanel.add(btnSepetiBosalt);
        altPanel.add(btnSiparisiOnayla);
        altPanel.add(lblToplamTutar);

        add(altPanel, BorderLayout.SOUTH);

        // Buton Aksiyonları ve Stack(Yığın) Bağlantıları

        // 1.Ürün Ekle Butonu -> push() çağrısı
        btnUrunEkle.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(ActionEvent e) {
                String urunAdi = "Ürün" + (sepetYigini.size() + 1);
                double fiyat = Math.round((Math.random() * 100 + 10) * 100.0) / 100.0;
                Urun yeniUrun = new Urun(sepetYigini.size() + 1, urunAdi, "Kategori1", fiyat, 1);

                // Yığına ekle (Custom Stack metodu)
                sepetYigini.push(yeniUrun);

                // Arayüze yansıt
                tabloModeli.addRow(new Object[]{yeniUrun.getId(), yeniUrun.getAd(), yeniUrun.getFiyat() + " TL"});
                toplamTutar += yeniUrun.getFiyat();
                lblToplamTutar.setText("Toplam Tutar: " + String.format("%.2f", toplamTutar) + " TL");

            }
        });

        // 2.Geri Al Butonu (Undo) -> pop() çağrısı
        btnGeriAl.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(ActionEvent e) {
                if (!sepetYigini.isEmpty()) {
                    // Yığından çıkar (Custom Stack pop metodu)
                    Urun cikarilanUrun = sepetYigini.pop();

                    //Tablodan son satırı sil
                    tabloModeli.removeRow(tabloModeli.getRowCount() - 1);
                    toplamTutar -= cikarilanUrun.getFiyat();
                    lblToplamTutar.setText("Toplam Tutar: " + String.format("%.2f", ToplamTutar) + " TL");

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
                sepetYigini.clear();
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
                if (sepetYigini.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Sepet boşken sipariş onaylanamaz!", "Hata", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                JOptionPane.showMessageDialog(null, "Sepet onaylandı ve sıradaki modüle aktarıldı!");
                sepetYigini.clear();
                tabloModeli.setRowCount(0);
                toplamTutar = 0.0;
                lblToplamTutar.setText("Toplam Tutar: 0.00 TL");

            }
        });
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SepetPenceresi().setVisible(true));
    }
}