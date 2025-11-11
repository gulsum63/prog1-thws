package lektion3;

import java.util.Scanner;

public class Schaltjahr {
    public static void main(String []args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Geben Sie bitte ein jahr ein :");
        int x= scanner.nextInt();
        if (((x % 4 == 0)&(x % 100 != 0)) || ((x % 4 == 0) && (x % 100 == 0) && (x % 400== 0))){
            System.out.println(x + " ist ein Schaltjahr");
        }
        else{
            System.out.println(x + " ist kein Schaltjahr");
        }

    }
}
