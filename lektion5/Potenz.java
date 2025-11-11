package lektion5;

import java.util.Scanner;

public class Potenz {
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("geben sie n werte: ");
        int n = scanner.nextInt();
        System.out.println("geben sie b werte: ");
        double b = scanner.nextDouble();
        double produkt = 1;
if (n > 0) {
    for (int i = 0; i < n; n-- )
    {
        produkt *= b;
    }
}
else if(n == 0) {
    produkt = 1;
}
else{
    for(int i = 0; i>n; n++)
    {
        produkt *= 1/b;
    }
}
System.out.println(produkt);


    }
}
