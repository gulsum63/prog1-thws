package lektion6;

import java.util.Scanner;

public class Rekursion {
    public static double berechnePotenz(double basis, int exponent){
        if (exponent == 0){
            return 1;
        }
        return basis * berechnePotenz(basis, (exponent -1));
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Geben Sie basis: ");
        double basis= sc.nextInt();

        System.out.println("Geben Sie bitte exponent: ");
        int exponent = sc.nextInt();

        double ergebnis = berechnePotenz(basis , exponent);

        System.out.println("Das Ergebnis von " + basis + "^" + exponent + " ist: " + ergebnis);

    }
}
