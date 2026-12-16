import java.util.ArrayList;
import java.util.List;



public class İslemYigini {
	
	// Yığının en üstündeki düğümü tutan referans
	private Node top;
	private int size; // Sepetteki toplam ürün sayısı
	
	// Yığın düğümü (Node) iç sınıfı
	private class Node {
		Urun data;
		Node next;
		
		public Node(Urun data) {
			this.data = data;
			this.next = null;
		}
	}
	
	// Constructor
	public İslemYigini() {
		this.top = null;
		this.size = 0;
	}
	
	// Yığın boş mu kontrolü (isEmpty)
	public boolean isEmpty() {
		return top == null;
	}
	
	// Sepete ürün ekleme (push - LIFO mantığı)[span_2](start_span)[span_2](end_span)
	public void push(Urun product) {
		Node newNode = new Node(product);
		newNode.next = top; // Yeni düğüm eski top`ı gösterir
		top = newNode;     // Top artık yeni düğüm olur
		size++;
	}
	
	// Son eklenen ürünü çıkarma / Geri al - Undo (pop)[span_3](start_span)[span_3](end_span)
	public Urun pop() {
		if (isEmpty()) {
			System.out.println("Uyarı: Sepet boş, geri alınacak işlem yok!");
			return null;
		}
		Urun poppedProduct = top.data; // En üstteki veriyi al
		top = top.next;                  // Top bir alta kaydırılır
		size--;
		return poppedProduct;
	}
	
	// En üstteki ürünü silmeden inceleme (peek)[span_4](start_span)[span_4](end_span)
	public Urun peek() {
		if (isEmpty()) {
			return null;
			
		}
		return top.data;
	}
	
	// Sepeti tamamen boşaltma (clear)[span_5](start_span)[span_5](end_span)
	public void clear() {
		top = null;
		size = 0;
	}
	
	// Sepetteki eleman sayısını döndürme
	public int size() {
		return size;
	}

	public List<String> yiginOzetiGetir() {
		List<String> liste = new ArrayList<>();
		Node gecici = top;
		while (gecici != null) {
			liste.add(gecici.data.getAd() + " (" + String.format("%.0f TL", gecici.data.getFiyat()) + ")");
			gecici = gecici.next;
		}
		return liste;
	}


}
