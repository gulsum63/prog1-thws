package lektion5;

import java.util.Scanner;

public class ReihenwerBerechnung {
    public static void main(String[] args) {
        double summe = 0;
        double summand;
        int k = 1;
        do {
            //summand = 1.0 / Math.pow(k, 2);
            summand = 6* (1.0 / Math.pow(k, 2));
            summe = summe + summand;
            k++;
            System.out.println("Iteration " + k + ": Summe = " + summe);
        }
        while (summand > 1E-5);
        //System.out.println(6*summe);
        System.out.println(summe);
    }
}
