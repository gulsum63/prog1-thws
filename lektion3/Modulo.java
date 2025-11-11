package lektion3;
import java.util.Scanner;

public class Modulo {
    public static void main(String[] args){
        Scanner scanner =new Scanner(System.in);
        System.out.println("Bitte geben Sie ein zahl ein: ");
        int x = scanner.nextInt();
        if ( x % 7 == 0){
            System.out.println(x + " ist duch 7 ganzzahlig teilbar");
        }
        else
        {
            System.out.println(x + " ist duch 7 nicht ganzzahlig teilbar");
        }
        //Der Modulo-Operator funktioniert auch mit negativen Zahlen.
        //System.out.println(-10 % 7); // Ausgabe: -3
        //In Java kann der Modulo-Operator (%) auch auf Fließkommazahlen angewendet werden, z.B. float oder double
        //System.out.println(10.5 % 3.2); // Ausgabe: 0.8999999999999995

    }

}
