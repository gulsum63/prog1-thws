package lektion4;

import java.util.Scanner;

public class FreierFall {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bitte Fallddauer in Sekunden eingeben: ");
        int t = scanner.nextInt();
        int g = 980665;
        double strecke;
        for(int i=1; i<=t; i++){
            strecke = 0.5*g*i*i;
            System.out.println("Zeit: " + i + " Sekunden: Zurückgelegte Strecke: " + strecke +" m" );

        }

    }

}
