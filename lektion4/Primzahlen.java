package lektion4;

import java.util.Scanner;

public class Primzahlen {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Bitte zu untersuchende Zahl eingeben: ");
            int zahl = scanner.nextInt();
            boolean istPrimzahl = true;
            if (zahl <= 1){
                istPrimzahl = false;            }
            else{
            for(int i = 2 ; i<= zahl/2; i++) {
                    if (zahl % i == 0) {
                        istPrimzahl = false; //if (zahl % i == 0) koşulu bir kez sağlanırsa, sayının asal olmadığı kesinleşir.
                        //Bu durumda, istPrimzahl = false; ile bayrak false olarak ayarlanır.
                        //Döngü devam etse bile, bir kez false olan bayrak tekrar true olamaz.
                        break;
                    }
                }
            if(istPrimzahl){
                System.out.println("Untersuchte Zahl ist eine Primzahl!");
            }
            else {
                System.out.println("Untersuchte Zahl ist keine Primzahl!");
            }
            }


        }
    }

