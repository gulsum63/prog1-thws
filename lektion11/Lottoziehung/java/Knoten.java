package lektion11.Lottoziehung.java;

public class Knoten {
    int lottozahl;
    Knoten next;

    public Knoten(int lottozahl){
        this.lottozahl = lottozahl;
    }

    public int getLottozahl() {
        return lottozahl;
    }
    public void setLottozahl(int lottozahl){
        this.lottozahl=lottozahl;
    }
}
