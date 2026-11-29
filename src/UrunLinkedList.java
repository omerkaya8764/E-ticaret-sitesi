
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
	sonuc+=gecici.urun.getAd()+" "+ gecici.urun.getFiyat() +"TL\n";
	toplam+=gecici.urun.getFiyat();
	gecici=gecici.next;
}

	sonuc+="Toplam:"+"toplam"+"TL";
		return sonuc;
}
public void urunSil(int id) {
	if(head==null){
		return;
	}
	if (head.urun.getId()==id) {
		head=head.next;
		return;
	}
Dugum onceki =head;
Dugum gecici=head.next;
	while(gecici!=null){
		if(gecici.urun.getId()==id){
			onceki.next=gecici.next;
				return;
		}
					onceki=gecici;
					gecici=gecici.next;
	}
}
}
