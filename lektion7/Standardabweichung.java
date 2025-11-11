package lektion7;

import java.util.Scanner;

public class Standardabweichung {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Anzahl der einzulesenden Werte: ");
        int menge = sc.nextInt();

        if (menge <= 0) {
            System.out.println("Hatalı giriş! Gireceğiniz değer sayısı 0'dan büyük olmalıdır.");
            return;
        }

        int[] zahlen = new int[menge];

        for(int i=0;i<= (menge -1); i++){
            System.out.println((i+1) + ". Wert: " + zahlen[i]);
            zahlen[i]=sc.nextInt();
        }
        int summe =zahlen[0];
        int klein=zahlen[0];
        int groß=zahlen[0];
        double durcschnitt;
        int x = zahlen[0];


        for(int i=1; i<= (menge -1); i++){
            if(zahlen[i]<zahlen[0]){
                klein=zahlen[0];
                groß=zahlen[0];
            }else{
                klein=klein;
                groß= zahlen[i];
            }
            summe += zahlen[i];
            x = zahlen[i];
            double y = ((x - summe/menge) * (x - summe/menge));

        }

        int durchschnitt = summe/menge;
        System.out.println("Kleinster Wert: " + klein);
        System.out.println("Groesster Wert: " + groß);
        System.out.println("Arithmetischer Mittelwert: " +durchschnitt);

    }

}
