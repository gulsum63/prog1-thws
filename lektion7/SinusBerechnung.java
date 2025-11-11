package lektion7;

import java.util.Scanner;

public class SinusBerechnung {
    public static double berechneSinus(double x){
        double zähler = 1.0;
        double nenner = 1.0;
        double summe = 1.0;
        double summand =x;
        int i;
        for(int k=1;summand > 1E-15|| summand < -1E-15; k++){
            i =((2*k) +1);
            zähler *= (-1)*x*x;
            nenner *= i*(i-1);
            summand= zähler/nenner;
            summe += summand;
        }
        return summe;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Geben Sie eine Zahl im grad ein:");
        double zahl= sc.nextInt();
        double ergebnis=berechneSinus(zahl);
        System.out.println("Der Sinus von " + zahl + " ist: " + ergebnis);
    }



}
