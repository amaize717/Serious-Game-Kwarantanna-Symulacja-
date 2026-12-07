import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;

public class Mapa extends JPanel{
    Image tlo;
    Panel panel;

    public Mapa(Panel panel){
        this.panel = panel;
        try{
            tlo = ImageIO.read(new File("mapa_pomorskie.jpg"));
        } catch (IOException e){
            System.out.println("Nie znaleziono pliku tła");
        }
        setPreferredSize(new Dimension(800,600));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int mx = e.getX();
                int my = e.getY();

                panel.wybraneMiasto = null;
                for (Miasto m : panel.miasta) {
                    if (m.zawiera(mx, my)) {
                        panel.wybraneMiasto = m;
                        panel.feedback.append("Wybrano miasto: " + m.nazwa + "\n");
                        break;
                    }
                }
                repaint();
            }
        });
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.drawImage(tlo,0,0, getWidth(), getHeight(), this);
        g2d.setStroke(new BasicStroke(3));
        g2d.setColor(Color.DARK_GRAY);

        g2d.drawLine(525, 220, 80, 170);
        g2d.drawLine(525, 220, 460, 60);
        g2d.drawLine(460, 60,  80, 170);
        g2d.drawLine(80, 170,  210, 310);
        g2d.drawLine(342, 335, 210, 310);
        g2d.drawLine(342, 335, 525, 220);
        g2d.drawLine(210, 310, 165, 545);
        g2d.drawLine(525, 220, 605, 525);
        g2d.drawLine(165, 545, 605, 525);
        g2d.drawLine(342, 335, 605, 525);

        g2d.setFont(new Font("Arial", Font.BOLD, 15));

        for (Miasto m : panel.miasta) {
            if (m.status == 0) {
                g2d.setColor(Color.GREEN);
            } else if (m.status == 1) {
                g2d.setColor(Color.RED);
            } else if (m.status == 2) {
                g2d.setColor(Color.BLUE);
            }

            g2d.fillOval(m.x, m.y, 30, 30);

            if (panel.wybraneMiasto == m) {
                g2d.setColor(Color.YELLOW);
                g2d.setStroke(new BasicStroke(4));
                g2d.drawOval(m.x - 2, m.y - 2, 34, 34);
                g2d.setStroke(new BasicStroke(3));
            }
            g2d.setColor(Color.BLACK);
            g2d.drawOval(m.x, m.y, 30, 30);
            g2d.drawString(m.nazwa, m.x - 5, m.y - 10);
        }
    }
}