import javax.swing.*;
import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.nio.file.Files;
import java.nio.file.Path;

public class Zdarzenia implements ActionListener {
    Okno okno;
    Menu_Glowne menuGlowne;
    JMenuBar pasekMenu;
    Panel panel;
    JMenuItem nowaGra;
    JMenuItem stanGry;
    JMenuItem wstrzymaj;
    JMenuItem historia;
    JMenuItem pomoc;
    int ostatniaTuraLeczenia = -10;

    public Zdarzenia(Okno okno, Menu_Glowne menuGlowne, JMenuBar pasekMenu, Panel panel, JMenuItem nowaGra, JMenuItem stanGry, JMenuItem wstrzymaj, JMenuItem historia, JMenuItem pomoc){
        this.okno = okno;
        this.menuGlowne = menuGlowne;
        this.pasekMenu = pasekMenu;
        this.panel = panel;
        this.nowaGra = nowaGra;
        this.stanGry = stanGry;
        this.wstrzymaj = wstrzymaj;
        this.historia = historia;
        this.pomoc = pomoc;
        this.menuGlowne.start.addActionListener(this);
        this.menuGlowne.wyjscie.addActionListener(this);
        this.panel.kwarantanna.addActionListener(this);
        this.panel.profilaktyka.addActionListener(this);
        this.panel.leczenie.addActionListener(this);
        this.panel.nastepny_dzien.addActionListener(this);
        this.panel.zapisz.addActionListener(this);
        this.nowaGra.addActionListener(this);
        this.stanGry.addActionListener(this);
        this.wstrzymaj.addActionListener(this);
        this.historia.addActionListener(this);
        this.pomoc.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == menuGlowne.start || e.getSource() == nowaGra){
            CardLayout cl = (CardLayout) okno.getContentPane().getLayout();
            cl.show(okno.getContentPane(), "GRA");
            okno.setJMenuBar(pasekMenu);
            panel.tura = 0;
            panel.punktyAkcji = 5;
            ostatniaTuraLeczenia = -10;
            panel.inicjalizujMiasta();
            panel.odswiezWidok();
            panel.feedback.append("Rozpoczęto symulację. Wylosowano pacjenta zero!\n");
            okno.repaint();
        }
        else if(e.getSource() == menuGlowne.wyjscie || e.getSource() == historia){
            System.exit(0);
        }
        else if(e.getSource() == panel.kwarantanna){
            int liczbaZakazonych = 0;
            for(Miasto m : panel.miasta) {
                if(m.status == 1) liczbaZakazonych++;
            }

            if(panel.wybraneMiasto == null) {
                panel.feedback.append("Najpierw kliknij miasto na mapie!\n");
            } else if(panel.wybraneMiasto.status != 1) {
                panel.feedback.append("Kwarantannę można nałożyć tylko na zakażone miasto!\n");
            } else if(liczbaZakazonych <= 1) {
                panel.feedback.append("Kwarantannę można nałożyć dopiero gdy zakażone jest więcej niż 1 miasto!\n");
            } else if(panel.punktyAkcji >= 3){
                panel.punktyAkcji -= 3;
                panel.wybraneMiasto.status = 2;
                panel.feedback.append("Kwarantanna w: " + panel.wybraneMiasto.nazwa + " (-3 PA)\n");
            } else {
                panel.feedback.append("Brak wystarczającej liczby PA na Kwarantannę!\n");
            }
            panel.odswiezWidok();
            okno.repaint();
        }
        else if(e.getSource() == panel.profilaktyka){
            if(panel.wybraneMiasto == null) {
                panel.feedback.append("Najpierw kliknij miasto na mapie!\n");
            } else if(panel.wybraneMiasto.status != 0) {
                panel.feedback.append("Profilaktykę można zastosować tylko na zdrowe miasto!\n");
            } else if(panel.wybraneMiasto.dniProfilaktyki > 0) {
                panel.feedback.append("To miasto ma już aktywną profilaktykę!\n");
            } else if(panel.tura - panel.wybraneMiasto.turaOstatniejProfilaktyki <= 1) {
                panel.feedback.append("Nie można nałożyć profilaktyki na to samo miasto w kolejnej turze!\n");
            } else if(panel.punktyAkcji >= 1){
                panel.punktyAkcji -= 1;
                panel.wybraneMiasto.dniProfilaktyki = 1;
                panel.wybraneMiasto.turaOstatniejProfilaktyki = panel.tura;
                panel.feedback.append("Zastosowano profilaktykę w: " + panel.wybraneMiasto.nazwa + " (-1 PA)\n");
            } else {
                panel.feedback.append("Brak wystarczającej liczby PA na Profilaktykę!\n");
            }
            panel.odswiezWidok();
            okno.repaint();
        }
        else if(e.getSource() == panel.leczenie){
            if(panel.wybraneMiasto == null) {
                panel.feedback.append("Najpierw kliknij miasto na mapie!\n");
            } else if(panel.wybraneMiasto.status != 1) {
                panel.feedback.append("Możesz leczyć tylko zakażone miasto!\n");
            } else if(panel.tura - ostatniaTuraLeczenia <= 1) {
                panel.feedback.append("Leczenie można stosować co drugą turę!\n");
            } else if(panel.punktyAkcji >= 5){
                panel.punktyAkcji -= 5;
                panel.wybraneMiasto.status = 0;
                ostatniaTuraLeczenia = panel.tura;
                panel.feedback.append("Wyleczono miasto: " + panel.wybraneMiasto.nazwa + " (-5 PA)\n");
            } else {
                panel.feedback.append("Brak wystarczającej liczby PA na Leczenie!\n");
            }
            panel.odswiezWidok();
            okno.repaint();
        }
        else if(e.getSource() == panel.nastepny_dzien){
            panel.tura++;
            panel.punktyAkcji = 5;

            java.util.List<Miasto> miastaDoZarazenia = new java.util.ArrayList<>();
            for(Miasto m : panel.miasta) {
                if(m.status == 1) {
                    for(Miasto sasiad : m.sasiadujaceMiasta) {
                        if(sasiad.status == 0 && sasiad.dniProfilaktyki == 0) {
                            if(!miastaDoZarazenia.contains(sasiad)) {
                                miastaDoZarazenia.add(sasiad);
                            }
                        }
                    }
                }
            }

            for(Miasto m : miastaDoZarazenia) {
                m.status = 1;
                panel.feedback.append("ALARM: Wirus rozprzestrzenił się na: " + m.nazwa + "!\n");
            }

            boolean wszystkieZdrowe = true;
            for(Miasto m : panel.miasta) {
                if(m.status == 1) {
                    wszystkieZdrowe = false;
                    break;
                }
            }

            if(wszystkieZdrowe) {
                java.util.Random rand = new java.util.Random();
                java.util.List<Miasto> dostepne = new java.util.ArrayList<>();
                for(Miasto m : panel.miasta) {
                    if(m.status != 2) dostepne.add(m);
                }
                if(!dostepne.isEmpty()) {
                    Miasto noweOgnisko = dostepne.get(rand.nextInt(dostepne.size()));
                    noweOgnisko.status = 1;
                    panel.feedback.append("MUTACJA: Wirus zmutował i pojawiło się nowe ognisko w: " + noweOgnisko.nazwa + "!\n");
                }
            }

            for(Miasto m : panel.miasta) {
                if(m.dniProfilaktyki > 0) {
                    m.dniProfilaktyki--;
                    if(m.dniProfilaktyki == 0) {
                        panel.feedback.append("INFORMACJA: Ochrona profilaktyczna w " + m.nazwa + " wygasła.\n");
                    }
                }
            }

            for(Miasto m : panel.miasta) {
                if(m.status == 2) {
                    m.status = 0;
                    panel.feedback.append("INFORMACJA: Kwarantanna w mieście " + m.nazwa + " dobiegła końca.\n");
                }
            }

            int zarazenieZasieg = 0;
            for(Miasto m : panel.miasta) {
                if(m.status == 1) zarazenieZasieg++;
            }

            if(panel.tura >= 10) {
                JOptionPane.showMessageDialog(okno, "Wygrana! Przetrwałeś 10 tur.", "Koniec Gry", JOptionPane.INFORMATION_MESSAGE);
                panel.feedback.append("WYGRANA: Szczepionka gotowa!\n");
            } else if(zarazenieZasieg >= 5) {
                JOptionPane.showMessageDialog(okno, "Przegrana! Zbyt wiele zakażeń.", "Koniec Gry", JOptionPane.WARNING_MESSAGE);
                panel.feedback.append("PRZEGRANA: Epidemia wymknęła się spod kontroli!\n");
            } else {
                panel.feedback.append("Rozpoczęto dzień " + panel.tura + ". PA odnowione do 5.\n");
            }
            panel.odswiezWidok();
            okno.repaint();
        }
        else if(e.getSource() == wstrzymaj){
            CardLayout cl = (CardLayout) okno.getContentPane().getLayout();
            cl.show(okno.getContentPane(), "MENU");
            okno.setJMenuBar(null);
        }
        else if(e.getSource() == stanGry || e.getSource() == panel.zapisz){
            try {
                String daneDoZapisu = "=== RAPORT Z GRY KWARANTANNA ===\n" + "Aktualny dzień: " + panel.tura + "\n" + "Pozostałe Punkty Akcji (PA): " + panel.punktyAkcji + "\n\n" + "Raport/Feedback:\n" + panel.feedback.getText();
                Files.writeString(Path.of("zapis_gry.txt"), daneDoZapisu);
                panel.feedback.append("Zapisano stan gry do pliku!\n");
            } catch (Exception ex) {
                panel.feedback.append("Nie udało się zapisać pliku!\n");
            }
        }
        else if(e.getSource() == pomoc){
            try {
                String trescInstrukcji = "=== INSTRUKCJA GRY: KWARANTANNA: SYMULACJA ===\n\n" +
                        "1. FAZA TURY GRACZA:\n" + "Masz do dyspozycji Punkty Akcji (PA). Kliknij miasto na mapie i wybierz akcję:\n" + " - Kwarantanna: -3 PA (blokuje miasto przed zakażeniem)\n" + " - Profilaktyka: -1 PA\n" + " - Leczenie: -5 PA (przywraca zdrowie)\n\n" +
                        "2. PROPAGACJA WIRUSA I NASTĘPNY DZIEŃ:\n" + "Kliknięcie „Następny dzień” kończy turę, odnawia 5 PA oraz uruchamia algorytm propagacji.\n\n" +
                        "3. WARUNKI KOŃCA:\n" + "Przetrwaj 10 tur (wygrana) lub nie dopuść do zakażenia 5 miast jednocześnie (przegrana).";
                Files.writeString(Path.of("instrukcja_gry.txt"), trescInstrukcji);
                JOptionPane.showMessageDialog(okno, trescInstrukcji, "Instrukcja Gry", JOptionPane.INFORMATION_MESSAGE);
                panel.feedback.append("Wygenerowano plik 'instrukcja_gry.txt' z zasadami.\n");
            } catch (Exception ex) {
                panel.feedback.append("Nie udało się wygenerować pliku instrukcji!\n");
            }
        }
    }
}