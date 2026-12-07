import java.util.List;
import java.util.ArrayList;

public class Miasto {
    String nazwa;
    int x, y;
    int status;
    public int dniProfilaktyki = 0;
    int turaOstatniejProfilaktyki = -10;
    public List<Miasto> sasiadujaceMiasta = new ArrayList<>();

    public Miasto(String nazwa, int x, int y, int status){
        this.nazwa = nazwa;
        this.x = x;
        this.y = y;
        this.status = status;
    }

    public boolean zawiera(int px, int py) {
        return px >= x && px <= x + 30 && py >= y && py <= y + 30;
    }
}