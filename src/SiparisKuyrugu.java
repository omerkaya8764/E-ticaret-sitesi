public class SiparisKuyrugu {

    private class Node {
        String siparisOzeti;
        double toplamTutar;
        Node next;

        public Node(String siparisOzeti, double toplamTutar) {
            this.siparisOzeti = siparisOzeti;
            this.toplamTutar = toplamTutar;
            this.next = null;
        }
    }

    private Node front; //kuyruk başı
    private Node rear;  // kuyruk sonu
    private int size;

    public SiparisKuyrugu() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return front == null;

    }

    public void enqueue(String siparisOzeti, double toplamTutar) {
        Node yeniNode = new Node(siparisOzeti, toplamTutar);
        if (isEmpty()) {

            front = yeniNode;
            rear = yeniNode;
        } else {

            rear.next = yeniNode;
            rear = yeniNode;
        }
        size++;
    }

    public String dequeue() {

        if (isEmpty()) {
            return "Bekleyen sipariş yok.";

        }

        String islenen = front.siparisOzeti + " (" + String.format("%.2f", front.toplamTutar) + "TL";
        front = front.next;
        if (front == null) {
            rear = null;

        }
        size--;
        return islenen;
    }


    // KUYRUKTA BEKLEYEN TUM SIPARISLERI LİSTELE

    public String kuyruguListele() {
        if (isEmpty()) {
            return "Kuyrukta bekleyen sipariş bulunmuyor.";
        }
        StringBuilder sb = new StringBuilder();
        Node gecici = front;
        int sira = 1;
        while (gecici != null) {
            sb.append(sira).append(".Sipariş  :")
                    .append(gecici.siparisOzeti)
                    .append(" - Tutar :").append(String.format("%.2f", gecici.toplamTutar)).append("TL\n");
            gecici = gecici.next;
            sira++;

        }
        return sb.toString();

    }

    public int size() {
        return size;

    }
}
















