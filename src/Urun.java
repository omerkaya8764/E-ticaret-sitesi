public class Urun {

 int id;
 String ad;
 String kategori;
 double fiyat;
 int stok;


 public Urun(int id, String ad, String kategori, double fiyat, int stok){

     this.id=id;
     this.ad=ad;
     this.kategori=kategori;
     this.fiyat=fiyat;
     this.stok=stok;






 }

public int getid(){

     return id;
}

public String getAd(){

     return ad;
}
 public double getFiyat(){

     return fiyat;
 }






}
