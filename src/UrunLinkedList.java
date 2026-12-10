
public class UrunLinkedList {

private class Dugum {
	Urun urun;
	Dugum next;
	
	public Dugum (Urun urun) {
		this.urun=urun;
		this.next=null;
		
}
}	

private Dugum head;

//urun listenin basina eklenir
public void addFirst(Urun urun) {
	Dugum yeni=new Dugum(urun);
	yeni.next=head;
	head=yeni;
}

//urun sona eklenir
public void addLast (Urun urun) {
	Dugum yeni= new Dugum(urun);
	if (head==null){
		head=yeni;
		return;
	}
Dugum gecici=head;
	while(gecici.next!=null){
		gecici=gecici.next;
} gecici.next=yeni;
}

public String sepetiGetir () { 
	if (head==null) {
		return "Sepetiniz su an bos.";
	}

	String sonuc="";
	double toplam=0.0;

Dugum gecici=head;
while (gecici!=null){
	sonuc+=gecici.urun.ad+" "+ gecici.urun.fiyat +"TL\n";
	toplam+=gecici.urun.fiyat;
	gecici=gecici.next;
}

	sonuc+="Toplam Tutar:"+toplam+"TL";
		return sonuc;
}
public void urunSil(int id) {
	if(head==null){
		return;
	}
	if (head.urun.id==id) {
		head=head.next;
		return;
	}
Dugum onceki =head;
Dugum gecici=head.next;
	while(gecici!=null){
		if(gecici.urun.id==id){
			onceki.next=gecici.next;
				return;
		}
					onceki=gecici;
					gecici=gecici.next;
	}
	
}
public void temizle() {

	head = null;

}
public void tabloyaAktar(javax.swing.table.DefaultTableModel model){
	Dugum gecici = head;
	while (gecici != null){
		model.addRow(new Object [] {gecici.urun.id, gecici.urun.ad, gecici.urun.fiyat + "TL"});
		gecici = gecici.next;
	}
}
public double toplamTutarHesapla(){
	double toplam =0.0;
	Dugum gecici = head;
	while (gecici != null){
		toplam += gecici.urun.fiyat;
		gecici = gecici.next;

	}
	return toplam;
}


public boolean stokKontrolEt() {
	Dugum gecici = head;
	while (gecici != null) {
		if (gecici.urun.stok <= 0) {
			return false;

		}
		gecici = gecici.next;
	}
	return true;

}
public void stoklariDus(){
	Dugum gecici = head;
	while (gecici != null) {
		if(gecici.urun.stok >0){
			gecici.urun.stok --;
		}
		gecici = gecici.next;
	}
}





}
