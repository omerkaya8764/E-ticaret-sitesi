import javax.swing.*;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.*;





public class GirisEkrani extends JFrame {

    Musteri musteri= new Musteri("Ahmet", "YILDIZ", 1, "quasar@inonu.edu.tr", 35000.0, "123456789");


    public GirisEkrani() {


        setTitle("İnonu Store- Giriş");
        setSize(350, 220);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 1, 5, 5));

        JTextField txtMail = new JTextField("quasar@inonu.edu.tr");
        JPasswordField txtSifre = new JPasswordField("123456789");
        ((AbstractDocument) txtSifre.getDocument()).setDocumentFilter(new DocumentFilter(){
    @Override
            public void replace(FilterBypass fb, int offset, int length, String text , AttributeSet attrs) throws
            BadLocationException{
        if(fb.getDocument().getLength()-length + (text !=null ? text.length() : 0)<=9){
            super.replace(fb, offset, length, text, attrs);


                }
            }

        });
        JButton btnGiris = new JButton("Giriş Yap");

        add(new JLabel("E-Posta"));
        add(txtMail);
        add(new JLabel("Şifre (Maks. 9 karakter)"));
        add(txtSifre);
        add(btnGiris);

        btnGiris.addActionListener(e -> {
            String sifre = new String(txtSifre.getPassword());
            if (txtMail.getText().trim().equals(musteri.mail) && sifre.equals(musteri.sifre)) {
                new MagazaEkrani(musteri).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Hatalı e-posta veya şifre!");
            }


        });
    }
    public static void main (String[] args){

        new GirisEkrani().setVisible(true);




    }







}
