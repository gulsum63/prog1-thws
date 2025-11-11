package lektion8;


public class Auto {
    String marke;
    int hubraum;
    String farbe;
    String typ;

    public void anzeigen() {
        System.out.println("Marke: " + marke);
        System.out.println("Hubraum: " + hubraum + " ccm");
        System.out.println("Farbe: " + farbe);
        System.out.println("Typ: " + typ);
    }
}

