// liblingsAuto.java
package lektion9;

import lektion9.AutoKonstruktor;

public class liblingsAuto_K{
    public static void main(String[] args) {
        // Autos mit Konstruktor erstellen
        AutoKonstruktor[] autos = new AutoKonstruktor[3];

        autos[0] = new AutoKonstruktor("Audi", 0, "Schwarz", "Cabrio");
        autos[1] = new AutoKonstruktor("Mercedes", 400, "Schwarz", "Limousine");
        autos[2] = new AutoKonstruktor("BMW", 300, "Grau", "SUV");

        // Größtes Hubraum-Auto ermitteln
        AutoKonstruktor groesstesHubraumAuto = autos[0];
        for (int i = 1; i < autos.length; i++) {
            if (autos[i].getHubraum() > groesstesHubraumAuto.getHubraum()) {
                groesstesHubraumAuto = autos[i];
            }
        }

        // Ausgabe des Autos mit dem größten Hubraum
        System.out.println("Das Auto mit dem größten Hubraum: ");
        groesstesHubraumAuto.anzeigen();

        // Hubraum eines Autos ändern
       /*System.out.println("\nÄnderung des Hubraums für Mercedes:");
        autos[1].setHubraum(1000); // Gültiger Hubraum
        autos[1].anzeigen();*/

        System.out.println("\nUngültigen Hubraum setzen:");
        autos[1].setHubraum(-500); // Ungültiger Hubraum
        autos[1].anzeigen();
    }
}
