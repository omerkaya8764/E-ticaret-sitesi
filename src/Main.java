public class Main {


    public static void main(String[] args) {


        System.out.println("E- Ticaret Sitesi Veri Yapıları Projesi startinggg..");

        // veri tabanı oolarak kullanacağımız ağacı diriltme bölgesi
        UrunAgaci veritabani = new UrunAgaci();

        Urun u1 = new Urun(105, "Laptop", "Elektronik", 40000.0, 10);
        Urun u2 = new Urun(102, "Tablet", "Elektronik", 25000.0, 50);
// ağac yapısı için tablet ve laptop örnekleri girildi

        //  bu ağaç metodları kodlandıkça ürünler burada oluşacak test edilecek
        // örnek olaraık Urun u1 = new Urun (105, "Laptop", "Elektronik", 25.600, 10)
        // ÜST KISIMDA ÜRÜNLERİN GENEL ÖZELLİĞİ YANİ YAPISI GÖSTERİLMİŞTİR
        // HER ÜRÜN UNİQUE BİR İD YE SAHİP OLACAK VE EKSTRA URUN CLASSINDA YER ALAN ÖZELLİKLERE SAHİP OLACAK

        veritabani.urunEkle(u1);
        veritabani.urunEkle(u2);

//
    }

}

// "Ağaçta Ara" Butonu kodu
btnAgactaAra.addActionListener(new ActionListener() {
    @Override 
    public void actionPerformed(ActionEvent e) {
        try {
            // 1.Metin kutusundaki ID`yi al ve tam sayıya çevir
            String girilenMetin = txtArananId.getText().trim();
            if (girilenMetin.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Lütfen bir ID girin.");
                return;
            }
            int arananId = Integer.parseInt(girilenMetin);

            // 2. UrunAgaci sınıfındaki urunAra metodunu çağır
            Urun bulunanUrun = urunAgaci.urunAra(arananId);

            // 3. Sonucu ekrandaki metin alanına (JTextArea)yazdır
            if (bulunanUrun != null) {
                txtSonucAlani.setText("Ürün bulundu:\n" + bulunanUrun.toString());
            } else {
                txtSonucAlani.setText(arananId + " ID numaralı ürün bulunamadı.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Lütfen geçerli bir sayı girin.");
        }
    }
});

// "Tüm Kataloğu Listele" Butonu kodu
btnKatalogListele.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        // 1. UrunAgaci sınıfındaki inOrderListele metodunu çağır
        String tumListe = urunAgaci.inOrderListele();

        // 2. Dönen String`i ekrandaki metin alanına (JTextArea) yazdır
        txtSonucAlani.setText("=== ÜRÜN KATALOĞU (ID`ye Göre Sıralı) ===\n" + tumListe);
    }
});