import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class Panel extends JPanel {
    public int tura = 0;
    public int punktyAkcji = 5;
    public List<Miasto> miasta = new ArrayList<>();
    public Miasto wybraneMiasto = null;

    JLabel licznik_tury = new JLabel();
    JLabel punkty_akcji = new JLabel();
    JButton kwarantanna = new JButton("Kwarantanna (3 PA)");
    JButton profilaktyka = new JButton("Profilaktyka (1 PA)");
    JButton leczenie = new JButton("Leczenie (5 PA)");
    JButton nastepny_dzien = new JButton("Następny dzień");
    JTextArea feedback = new JTextArea();
    JButton zapisz = new JButton("Zapisz raport");

    public Panel() {
        setPreferredSize(new Dimension(280, 600));
        setLayout(new FlowLayout(FlowLayout.CENTER, 280, 10));
        JLabel tytul = new JLabel("PANEL STEROWANIA");
        tytul.setFont(new Font("Arial", Font.BOLD, 15));
        add(tytul);
        licznik_tury.setFont(new Font("Arial", Font.PLAIN, 13));
        add(licznik_tury);
        punkty_akcji.setFont(new Font("Arial", Font.PLAIN, 13));
        add(punkty_akcji);
        kwarantanna.setPreferredSize(new Dimension(240, 35));
        profilaktyka.setPreferredSize(new Dimension(240, 35));
        leczenie.setPreferredSize(new Dimension(240, 35));
        nastepny_dzien.setPreferredSize(new Dimension(240, 40));
        nastepny_dzien.setBackground(new Color(120, 210, 120));
        add(kwarantanna);
        add(profilaktyka);
        add(leczenie);
        add(nastepny_dzien);
        JLabel raport = new JLabel("Raport / Feedback:");
        raport.setFont(new Font("Arial", Font.BOLD, 12));
        add(raport);
        feedback.setEditable(false);
        feedback.setLineWrap(true);
        feedback.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(feedback);
        scroll.setPreferredSize(new Dimension(240, 110));
        add(scroll);
        zapisz.setPreferredSize(new Dimension(240, 35));
        add(zapisz);
        inicjalizujMiasta();
        odswiezWidok();
    }

    public void inicjalizujMiasta(){
        miasta.clear();
        Miasto gdansk = new Miasto("Gdańsk", 510, 205, 0);
        Miasto slupsk = new Miasto("Słupsk", 65, 155, 0);
        Miasto bytow = new Miasto("Bytów", 195, 295, 0);
        Miasto koscierzyna = new Miasto("Kościerzyna", 327, 320, 0);
        Miasto czluchow = new Miasto("Człuchów", 150, 530, 0);
        Miasto puck = new Miasto("Puck", 445, 45, 0);
        Miasto kwidzyn = new Miasto("Kwidzyn", 590, 510, 0);

        miasta.add(gdansk);
        miasta.add(slupsk);
        miasta.add(bytow);
        miasta.add(koscierzyna);
        miasta.add(czluchow);
        miasta.add(puck);
        miasta.add(kwidzyn);

        gdansk.sasiadujaceMiasta.add(slupsk);
        gdansk.sasiadujaceMiasta.add(puck);
        gdansk.sasiadujaceMiasta.add(koscierzyna);
        gdansk.sasiadujaceMiasta.add(kwidzyn);

        slupsk.sasiadujaceMiasta.add(gdansk);
        slupsk.sasiadujaceMiasta.add(puck);
        slupsk.sasiadujaceMiasta.add(bytow);

        puck.sasiadujaceMiasta.add(gdansk);
        puck.sasiadujaceMiasta.add(slupsk);

        bytow.sasiadujaceMiasta.add(slupsk);
        bytow.sasiadujaceMiasta.add(koscierzyna);
        bytow.sasiadujaceMiasta.add(czluchow);

        koscierzyna.sasiadujaceMiasta.add(gdansk);
        koscierzyna.sasiadujaceMiasta.add(bytow);
        koscierzyna.sasiadujaceMiasta.add(kwidzyn);

        czluchow.sasiadujaceMiasta.add(bytow);
        czluchow.sasiadujaceMiasta.add(kwidzyn);

        kwidzyn.sasiadujaceMiasta.add(gdansk);
        kwidzyn.sasiadujaceMiasta.add(koscierzyna);
        kwidzyn.sasiadujaceMiasta.add(czluchow);

        java.util.Random rand = new java.util.Random();
        Miasto pacjentZero = miasta.get(rand.nextInt(miasta.size()));
        pacjentZero.status = 1;
        wybraneMiasto = null;
    }

    public void odswiezWidok(){
        licznik_tury.setText("Dzień: " + tura);
        punkty_akcji.setText("Punkty Akcji (PA): " + punktyAkcji);
    }
}