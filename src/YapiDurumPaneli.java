import javax.swing.*;
import java.awt.*;
import java.util.List;

public class YapiDurumPaneli extends JPanel {

    public YapiDurumPaneli() {
        setBackground(ModernTema.ARKA_PLAN);
        setLayout(new GridLayout(1, 2, 14, 0));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        yenile(List.of(), List.of());
    }

    public void yenile(List<String> fifoKuyruk, List<String> lifoYigin) {
        List<String> kuyruk = (fifoKuyruk != null) ? fifoKuyruk : List.of();
        List<String> yigin = (lifoYigin != null) ? lifoYigin : List.of();

        removeAll();

        add(kartSutunuOlustur(
                "Sipariş Kuyruğu (FIFO)",
                kuyruk,
                new Color(14, 165, 233),
                "Kargo Çıkışı",
                "Son Gelen"
        ));

        add(kartSutunuOlustur(
                "İşlem Yığını (LIFO)",
                yigin,
                new Color(168, 85, 247),
                "Sıradaki Geri Al",
                "En Eski"
        ));

        revalidate();
        repaint();
    }

    private JPanel kartSutunuOlustur(String baslik, List<String> elemanlar,
                                     Color vurgu, String ilkRozet, String sonRozet) {
        JPanel sutun = new JPanel(new BorderLayout(0, 8));
        sutun.setBackground(ModernTema.KART_ARKA);
        sutun.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ModernTema.KENARLIK, 1),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        JLabel baslikEtiketi = new JLabel(baslik + "  [" + elemanlar.size() + "]");
        baslikEtiketi.setForeground(Color.WHITE);
        baslikEtiketi.setFont(new Font("SansSerif", Font.BOLD, 13));
        sutun.add(baslikEtiketi, BorderLayout.NORTH);

        JPanel listePanel = new JPanel();
        listePanel.setOpaque(false);
        listePanel.setLayout(new BoxLayout(listePanel, BoxLayout.Y_AXIS));

        if (elemanlar.isEmpty()) {
            JLabel bosEtiket = new JLabel("Kayıt bulunmuyor");
            bosEtiket.setForeground(ModernTema.YUMUSAK_YAZI);
            bosEtiket.setFont(new Font("SansSerif", Font.ITALIC, 12));
            listePanel.add(bosEtiket);
        } else {
            for (int i = 0; i < elemanlar.size(); i++) {
                boolean ilkMi = (i == 0);
                boolean sonMi = (i == elemanlar.size() - 1);

                JPanel kart = new JPanel(new BorderLayout(8, 0));
                kart.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
                kart.setPreferredSize(new Dimension(240, 42));
                kart.setBackground(ilkMi ? vurgu.darker() : ModernTema.TUVAL_ARKA);
                kart.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(ilkMi ? vurgu : ModernTema.KENARLIK, 1),
                        BorderFactory.createEmptyBorder(6, 10, 6, 10)
                ));

                JLabel metinEtiketi = new JLabel((i + 1) + ". " + elemanlar.get(i));
                metinEtiketi.setForeground(Color.WHITE);
                metinEtiketi.setFont(new Font("SansSerif", ilkMi ? Font.BOLD : Font.PLAIN, 12));

                String rozet = ilkMi ? ilkRozet : (sonMi ? sonRozet : "");
                JLabel rozetEtiketi = new JLabel(rozet);
                rozetEtiketi.setForeground(ilkMi ? new Color(250, 204, 21) : ModernTema.YUMUSAK_YAZI);
                rozetEtiketi.setFont(new Font("SansSerif", Font.BOLD, 11));

                kart.add(metinEtiketi, BorderLayout.CENTER);
                kart.add(rozetEtiketi, BorderLayout.EAST);

                listePanel.add(kart);
                listePanel.add(Box.createVerticalStrut(6));
            }
        }

        JScrollPane kaydirma = new JScrollPane(listePanel);
        kaydirma.setBorder(BorderFactory.createEmptyBorder());
        kaydirma.getViewport().setBackground(ModernTema.KART_ARKA);
        sutun.add(kaydirma, BorderLayout.CENTER);

        return sutun;
    }
}
