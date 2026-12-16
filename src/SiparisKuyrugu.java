import java.util.ArrayList;
import java.util.List;
public class SiparisKuyrugu {

    private class Dugum {
        Siparis siparis;
        Dugum next;

        public Dugum(Siparis siparis) {
            this.siparis=siparis;
            this.next=null;
        }
    }

    private Dugum front; // Kuyruğun başı
    private Dugum rear; // Kuyruğun sonu
    private int size;

    private List<Siparis> kargodakiSiparisler = new ArrayList<>();

    public SiparisKuyrugu() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return front==null;
    }
    //Kuyruggun sonuna onaylanan siparişi ekler
    public void enqueue(Siparis s) {
        Dugum yeniDugum = new Dugum(s);
        if (isEmpty()) {
            front=yeniDugum;
            rear=yeniDugum;

        } else {
            rear.next=yeniDugum;
            rear=yeniDugum;
        }
        size++;
    }

    // Sıradaki ilk siparişi kuyruktan çıkaırr ve "Kargoda" yapar
    public Siparis dequeue() {
        if (isEmpty()) {
            return null;
        }
        Siparis cikarilan = front.siparis;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;

        cikarilan.durum = "Kargoda";
        kargodakiSiparisler.add(cikarilan);
        return cikarilan;
    }

    //Sıradaki ilk siparişi çıkarmadan gösterir
    public Siparis peek() {
        if (isEmpty()) {
            return null;
        }
        return front.siparis;
    }

    public Siparis front() {
        return peek();
    }

    public int size() {
        return size;
    }

    public List<Siparis> bekleyenSiparisleriGetir() {
        List<Siparis> liste = new ArrayList<> ();
        Dugum gecici = front;
        while (gecici != null) {
            liste.add(gecici.siparis);
            gecici= gecici.next;
        }
        return liste;
    }
    public List<Siparis> kargodakiSiparisleriGetir() {
        return kargodakiSiparisler;
    }
    public boolean teslimEdildiYap(int siparisNo) {
        for (Siparis s: kargodakiSiparisler) {
            if (s.siparisNo == siparisNo && s.durum.equals("Kargoda")) {
                s.durum = "Teslim Edildi";
                return true;
            }
        }
        return false;
    }
    public List<String> kuyrukOzetiGetir() {
        List<String> liste = new ArrayList<>();
        Dugum gecici = front;
        while (gecici != null) {
            liste.add("#" + gecici.siparis.siparisNo + " - " + gecici.siparis.musteriAdSoyad
                    + " (" + String.format("%.0f TL", gecici.siparis.toplamTutar) + ")");
            gecici = gecici.next;
        }
        return liste;
    }

}
    

















