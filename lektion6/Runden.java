package lektion6;

public class Runden {
    public static int rundenAufGanzzahl(double zahl) {
        double nachkommaTeil = zahl - (int) zahl;
        int ganzzahlTeil = (int) zahl;

        if (nachkommaTeil < 0.5)
            return ganzzahlTeil;
        else
            return ganzzahlTeil + 1;
    }
    public static double rundenAufnachkommastellen(double zahl, int nachkommastellen){
        int faktor = 1;
        for(int i = 1; i < nachkommastellen; i++){
            faktor *= 10;
        }
        zahl *= faktor;
        double gerundeteZahl = rundenAufGanzzahl(zahl);
        return gerundeteZahl / faktor;
    }
    // Main-Methode zum Testen
    public static void main(String[] args) {
        double zahl = 3.14159265359;  // Beispielzahl
        int nachkommastellen = 3;      // Anzahl der Nachkommastellen
        double gerundeteZahl = rundenAufnachkommastellen(zahl, nachkommastellen);
        System.out.println("Gerundete Zahl: " + gerundeteZahl);  // Ausgabe des Ergebnisses
    }
}