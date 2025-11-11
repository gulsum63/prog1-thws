package lektion3;

import java.util.Scanner;

public class Einzelzeichen {
    public static void main (String [] args){
        //Scanner zum Einlesen der Eingabe
        Scanner scanner = new Scanner(System.in);
        System.out.print("Bitte ein einzelnes Zeichen eingeben:");
        String input= scanner.nextLine();

        //überprüfen, ob genau ein Zeichen eingegeben wurde
        if (input.length() != 1){
            System.out.println("Bitte geben Sie genau ein einzelnes Zeichen ein.");
            return;


        }
        char zeichen= input.charAt(0);

        //Prüfen, ob es sich um einen Großbuchstaben handelt
        if (zeichen >= 'A' && zeichen <= 'Z'){
            System.out.println ("Großbufchstabe");
            ;
        }

        // Prüfen, ob es sich um eine hexadezimale ziffer handelt
        if ((zeichen >= '0' && zeichen <= '9' ) ||
        (zeichen >= 'a' && zeichen <='f') ||
        (zeichen >= 'A' && zeichen <= 'F')){
        System.out.println("binäre ziffer");

        }
        // wenn das Zeichen keine der Kategorien erfüllt
        else{
            System.out.println("Unbekannt");

        }




    }
}
