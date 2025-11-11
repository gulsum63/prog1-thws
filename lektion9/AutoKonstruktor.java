// Auto.java
package lektion9;

public class AutoKonstruktor {
    // Attribute
    private String marke;
    private int hubraum; // in ccm
    private String farbe;
    private String typ;

    // Konstruktor
    public AutoKonstruktor(String marke, int hubraum, String farbe, String typ) {
        this.marke = marke;
        this.farbe = farbe;
        this.typ = typ;

        // Validierung des Hubraums
        if (hubraum > 0) {
            this.hubraum = hubraum;
        } else {
            this.hubraum = 1600; // Standardwert bei ungültigem Hubraum
        }
    }

    // Getter und Setter für Hubraum
    public int getHubraum() {
        return hubraum;
    }

    public void setHubraum(int ccm) {
        if (ccm > 0) { // Nur bei gültigem Wert ändern
            this.hubraum = ccm;
        } else {
            System.out.println("Ungültiger Hubraum: Der Wert muss größer als 0 sein.");
        }
    }

    // Getter und Setter für andere Attribute
    public String getMarke() {
        return marke;
    }

    public void setMarke(String marke) {
        this.marke = marke;
    }

    public String getFarbe() {
        return farbe;
    }

    public void setFarbe(String farbe) {
        this.farbe = farbe;
    }

    public String getTyp() {
        return typ;
    }

    public void setTyp(String typ) {
        this.typ = typ;
    }

    // Methode zur Anzeige der Informationen
    public void anzeigen() {
        System.out.println("Marke: " + marke);
        System.out.println("Hubraum: " + hubraum + " ccm");
        System.out.println("Farbe: " + farbe);
        System.out.println("Typ: " + typ);
    }
}
