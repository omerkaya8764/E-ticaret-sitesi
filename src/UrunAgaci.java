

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
        if (mevcutDugum==null) {
            return null;

        }

        // Aranan ID daha küçükse sola, daha büyükse sağa git
        if (arananId == mevcutDugum.urun.id) {
            return mevcutDugum.urun;
        }
        if (arananId<mevcutDugum.urun.id){
            return urunAraRec(mevcutDugum.sol, arananId);
        }
        else {
            return urunAraRec(mevcutDugum.sag, arananId);

        }
    }

    // inOrderListele() metodunu yaz
    public String inOrderListele() {
        if (kok == null) {
            return "Katalogda henüz ürün bulunmuyor.";
        }

        StringBuilder sb = new StringBuilder();
        inOrderRec(kok, sb);
        return sb.toString();
    }

    // Yardımcı özyinelemeli (recursive) gezinme metodu
    private void inOrderRec(Dugum mevcutDugum, StringBuilder sb) {
        if (mevcutDugum != null) {
            inOrderRec(mevcutDugum.sol, sb);
            sb.append("ID: ").append(mevcutDugum.urun.id)
                            .append(" -Ad: ").append(mevcutDugum.urun.ad)
                            .append("-Fiyat: ").append(mevcutDugum.urun.fiyat)
                            .append("TL\n");
            inOrderRec(mevcutDugum.sag, sb);
        }
    }
    // ürün kartları

    public int dugumSayisi(){
        return dugumSayisiRec(kok);

    }
    private int dugumSayisiRec(Dugum dugum){
        if (dugum == null) return 0;
        return 1 + dugumSayisiRec(dugum.sol) +dugumSayisiRec(dugum.sag);

    }
    public Urun[] tumUrunleriDiziyeAktar(){
        Urun[] dizi = new  Urun[dugumSayisi()];
        diziyeDoldurRec (kok, dizi, new int[] {0});
        return dizi;
    }
    private void diziyeDoldurRec(Dugum dugum, Urun[] dizi,int[] indeks){
        if(dugum != null){
            diziyeDoldurRec(dugum.sol, dizi, indeks);
            dizi[indeks[0]++] = dugum.urun;
            diziyeDoldurRec(dugum.sag, dizi, indeks);
        }

    }








}
