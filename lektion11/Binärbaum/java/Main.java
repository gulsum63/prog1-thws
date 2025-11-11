package lektion11.Binärbaum.java;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Baum woerterbuch = new Baum();
        woerterbuch.einfuegen(new Knoten("hello", "An expression of greeting"));
        woerterbuch.einfuegen(new Knoten("goodbye", "An expression of farewell"));

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Optionen: <insert>, <search>, <print>, <quit>");
            String input = scanner.nextLine().trim().toLowerCase();

            switch (input) {
                case "insert":
                    System.out.println("Geben Sie ein Wort ein:");
                    String wort = scanner.nextLine().trim();
                    System.out.println("Geben Sie die Bedeutung ein:");
                    String bedeutung = scanner.nextLine().trim();
                    woerterbuch.einfuegen(new Knoten(wort, bedeutung));
                    break;

                case "search":
                    System.out.println("Welches Wort möchten Sie suchen?");
                    String suchwort = scanner.nextLine().trim();
                    String result = woerterbuch.search(suchwort);
                    if (result != null) {
                        System.out.println("Bedeutung: " + result);
                    }
                    break;

                case "print":
                    System.out.println("Inhalt des Wörterbuchs:");
                    woerterbuch.baumAusgeben();
                    break;

                case "quit":
                    System.out.println("Programm beendet.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Ungültige Eingabe.");
            }
        }
    }
}
