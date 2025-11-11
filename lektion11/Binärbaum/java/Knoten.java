package lektion11.Binärbaum.java;

public class Knoten {
    String wort;
    String bedeutung; // Namensänderung zur einheitlichen Konvention
    Knoten left;
    Knoten right;

    public Knoten(String wort, String bedeutung) {
        this.wort = wort;
        this.bedeutung = bedeutung;
    }

    public String getWort() {
        return wort;
    }

    public String getBedeutung() {
        return bedeutung;
    }
}
