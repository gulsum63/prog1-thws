package lektion4;

import java.util.Scanner;

public class Querprodukt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x = 0;
        int querprodukt = 1;
        boolean istGültig = false;


        while (!istGültig) {
            System.out.print("Geben Sie bitte eine Zahl ein: ");
            x = scanner.nextInt();

            if (x < 1 || x > 1000000) {
                System.out.println("FEHLER – Zahl ist ungueltig.");
            } else {
                istGültig = true;

            }

        }
        while (x > 0) {
            int rest = x % 10;  // Son rakamı al
            querprodukt *= rest; // Rakamları çarp
            x /= 10;             // Sayının kalanını güncelle

        }
        System.out.println("Das Querprodukt der Zahl betraegt " + querprodukt);

    }
}
