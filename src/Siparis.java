public class Siparis {
    private static int sayac = 1001; // Sipariş numarası 1001,1002 diye otomotik artar
    public int siparisNo;
    public String musteriAdSoyad;
    public String urunOzeti;
    public double toplamTutar;
    public String durum; // Hazırlanıyor, Kargoda veya Teslim Edildi

    public Siparis(String musteriAdSoyad, String urunOzeti, double toplamTutar) {
        this.siparisNo = sayac++;
        this.musteriAdSoyad = musteriAdSoyad;
        this.urunOzeti = urunOzeti;
        this.toplamTutar = toplamTutar;
        this.durum = "Hazırlanıyor"; // İlk onaylanan siapriş "Hazırlanıyor" olarak başlar
    }
}    
    
    