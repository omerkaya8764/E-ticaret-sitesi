

public class UrunAgaci {



    class Dugum {

        Urun urun;
        Dugum sol;
        Dugum sag;


        public Dugum(Urun urun){

            this.urun=urun;
            sol=null;
            sag=null;

        }

    }

Dugum kok;

    public UrunAgaci(){

        kok=null;

    }

// TODO

    public void urunEkle(Urun yeniUrun){


        kok = ekleYardimci(kok, yeniUrun);
        System.out.println("veritabanina eklendi : "+ yeniUrun.ad + "(ID: " + yeniUrun.id+")");


    }

    private Dugum ekleYardimci (Dugum mevcutDugum, Urun yeniUrun){
        if (mevcutDugum == null) {
            return new  Dugum(yeniUrun);
        }

        if(yeniUrun.id<mevcutDugum.urun.id){

            mevcutDugum.sol =ekleYardimci(mevcutDugum.sol, yeniUrun);
        }

        else if(yeniUrun.id>mevcutDugum.urun.id){
            mevcutDugum.sag= ekleYardimci(mevcutDugum.sag, yeniUrun);
        }

        else{

            System.out.println("uyarı:" +yeniUrun.id + "ID numaralı ürün sistemde zaten var, tekrar eklenemez!");
        }

        return mevcutDugum;
    }




// TODO
    // Ürün ara metodunu döndür
    public Urun urunAra(int arananId){

        return urunAraRec(kok, arananId);
    }

    // Yardımcı özyinelemeli (recursive) arama metodu
    private Urun urunAraRec(Dugum mevcutDugum, int arananId){

        // Ağaç boşsa veya aranan ürün bulunamadıysa
        if (arananId == mevcut.urun.getId()) {
            return mevcut.urun;

        }

        // Aranan ID daha küçükse sola, daha büyükse sağa git
        if (arananId < mevcut.urun.getId()) {
            return urunAraRec(mevcut.sol, arananId);
        } else {
            return urunAraRec(mevcut.sag, arananId);
        }
    }

    // inOrderListele() metodunu yaz
    public String inOrderListele() {
        if (kok == null) {
            return "Katalogda henüz ürün bulunmuyor.";
        }

        StringBuilder sb = new StringBuilder();
        inOrderListeleRec(kok, sb);
        return sb.toString();
    }

    // Yardımcı özyinelemeli (recursive) gezinme metodu
    private void inOrderRec(Dugum mevcut, StringBuilder sb) {
        if (mevcutDugum != null) {
            inOrderRec(mevcut.sol, sb);
            sb.append("ID: ").append(mevcut.urun.getId() + " - Ad: " + mevcut.urun.getAd() + " - Fiyat: " + mevcut.urun.getFiyat());
              .append("\n");
            inOrderRec(mevcut.sag, sb);
        }
    }

}
