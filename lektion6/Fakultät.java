package lektion6;

import java.util.Scanner;

public class Fakultät {

    /*public static int fak(int n){

        if (n == 0)
            return 1;
        return n * fak(n - 1);
    }*/
    public static long fak(int n) {
        long produkt = 1;
        for (long i = 1; i <= n; i++) {
            produkt *= i;

        }
        return produkt;
    }
   public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.println("Geben Sie bitte ein zahl ein: ");
    int zahl = scanner.nextInt();
    long fakultät = fak(zahl);
    System.out.println(zahl+ "!: " + fakultät);
        }
}
