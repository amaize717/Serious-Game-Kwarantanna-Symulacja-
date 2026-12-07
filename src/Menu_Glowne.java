import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Menu_Glowne extends JPanel {
    public JButton start = new JButton("Rozpocznij grę");
    public JButton wyjscie = new JButton("Wyjdź z gry");
    Image tlo;

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        g2d.drawImage(tlo,0,0, getWidth(), getHeight(), this);
    }

    public Menu_Glowne() {
        try{
            tlo = ImageIO.read(new File("monkeypox-virus-particles.jpg"));
        } catch (IOException e){
            System.out.println("Nie znaleziono pliku");
        }
        setPreferredSize(new Dimension(1000, 600));
        setLayout(new FlowLayout(FlowLayout.CENTER, 1000, 15));
        JLabel odstep = new JLabel();
        odstep.setPreferredSize(new Dimension(1000, 100));
        add(odstep);
        JPanel panelTytulu = new JPanel();
        panelTytulu.setBackground(new Color(0, 0, 0, 170));
        panelTytulu.setPreferredSize(new Dimension(420, 90));
        panelTytulu.setLayout(new FlowLayout(FlowLayout.CENTER, 1000, 5));

        JLabel tytul = new JLabel("Kwarantanna: Symulacja");
        tytul.setFont(new Font("Arial", Font.BOLD, 28));
        tytul.setForeground(Color.WHITE);
        panelTytulu.add(tytul);

        JLabel podtytul = new JLabel("Symulacja strategiczna");
        podtytul.setFont(new Font("Arial", Font.PLAIN, 15));
        podtytul.setForeground(new Color(220, 220, 220));
        panelTytulu.add(podtytul);

        add(panelTytulu);

        start.setFont(new Font("Arial", Font.BOLD, 14));
        start.setPreferredSize(new Dimension(260, 45));
        start.setBackground(new Color(100, 200, 100));
        add(start);

        wyjscie.setFont(new Font("Arial", Font.PLAIN, 14));
        wyjscie.setPreferredSize(new Dimension(260, 45));
        wyjscie.setForeground(new Color(200, 50, 50));
        add(wyjscie);
    }
}