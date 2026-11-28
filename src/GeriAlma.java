import java.util.Stack;

public class GeriAlma {
    private Stack<Integer> islemYigini;

    public GeriAlma() {
        this.islemYigini = new Stack<>();
    }

    public void push(int urunId) {
        islemYigini.push(urunId);
        System.out.println("Geri alma yığınına eklendi -> Ürün ID: " + urunId);
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Uyarı: Geri alınacak işlem bulunamadı (Yığın boş).");
            return -1;
        }
        return islemYigini.pop();
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Uyarı: Yığın şu an boş.");
            return -1;
        }
        return islemYigini.peek();
    }

    public boolean isEmpty() {
        return islemYigini.isEmpty();
    }
}