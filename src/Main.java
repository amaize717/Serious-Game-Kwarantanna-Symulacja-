import java.awt.*;
import javax.swing.*;

class Okno extends JFrame {
    Menu_Glowne menu;
    JPanel graPanel;
    JMenuBar pasekGry;
    JMenuItem nowaGra;
    JMenuItem stanGry;
    JMenuItem wstrzymaj;
    JMenuItem historia;
    JMenuItem pomoc;

    Okno(String nazwa, JMenuBar pasek, JMenuItem nowaGra, JMenuItem stanGry, JMenuItem wstrzymaj, JMenuItem historia, JMenuItem pomoc) {
        super(nazwa);
        this.pasekGry = pasek;
        this.nowaGra = nowaGra;
        this.stanGry = stanGry;
        this.wstrzymaj = wstrzymaj;
        this.historia = historia;
        this.pomoc = pomoc;
        setResizable(false);
        setLayout(new CardLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menu = new Menu_Glowne();
        Panel panel = new Panel();
        Mapa mapa = new Mapa(panel);
        graPanel = new JPanel(new BorderLayout());
        graPanel.add(mapa, BorderLayout.CENTER);
        graPanel.add(panel, BorderLayout.EAST);
        add(menu, "MENU");
        add(graPanel, "GRA");
        new Zdarzenia(this, menu, pasekGry, panel, nowaGra, stanGry, wstrzymaj, historia, pomoc);
        setSize(1000,600);
        pack();
    }
}
public class Main {
    public static void main(String[] args) {
        JMenuBar pasek = new JMenuBar();
        JMenu menuGra = new JMenu("Gra");
        JMenu menuPomoc = new JMenu("Pomoc");
        JMenuItem nowaGra = new JMenuItem("Rozpocznij od nowa");
        JMenuItem stanGry = new JMenuItem("Zapisz stan gry");
        JMenuItem wstrzymaj = new JMenuItem("Wyjdź do menu głównego");
        JMenuItem historia = new JMenuItem("Zakończ grę");
        JMenuItem pomoc = new JMenuItem("Instrukcja gry");
        menuGra.add(nowaGra);
        menuGra.addSeparator();
        menuGra.add(stanGry);
        menuGra.addSeparator();
        menuGra.add(wstrzymaj);
        menuGra.addSeparator();
        menuGra.add(historia);
        menuGra.addSeparator();
        menuPomoc.add(pomoc);
        pasek.add(menuGra);
        pasek.add(menuPomoc);
        Okno o = new Okno("Kwarantanna: Symulacja", pasek, nowaGra, stanGry, wstrzymaj, historia, pomoc);
        o.setVisible(true);
    }
}