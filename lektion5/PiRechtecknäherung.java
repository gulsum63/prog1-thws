package lektion5;

import java.util.Scanner;

public class PiRechtecknäherung {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in) ;
        System.out.println("Geben Sie bitte  die Anzahl der zu verwendenden Rechtecke eingeben " );
        int x = scanner.nextInt();
        double deltax = 1.0/x;
        double höhe = 1;
        double summe = 0.0;

        for(int i=0; i < x; i++ ){
            höhe = Math.sqrt(1 - Math.pow((i * deltax), 2));
            summe += 4 * (höhe * deltax);
        }
        System.out.println(summe);


    }

}
