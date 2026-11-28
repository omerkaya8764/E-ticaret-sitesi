public class Musteri {
    private int musteriId;
    private String adSoyad;
    private String email;
    private String adres;

    public Musteri(int musteriId, String adSoyad, String email, String adres) {
        this.musteriId = musteriId;
        this.adSoyad = adSoyad;
        this.email = email;
        this.adres = adres;
    }

    public int getMusteriId() {
        return musteriId;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public String getEmail() {
        return email;
    }

    public String getAdres() {
        return adres;
    }

    @Override
    public String toString() {
        return "Müşteri [ID=" + musteriId + ", Ad Soyad=" + adSoyad + ", E-posta=" + email + ", Adres=" + adres + "]";
    }
}

