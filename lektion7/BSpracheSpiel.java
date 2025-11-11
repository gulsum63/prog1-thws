package lektion7;

import java.util.Arrays;
import java.util.Scanner;

public class BSpracheSpiel {
    public static char[] spiel(String x) {
        char[] satz = x.toCharArray();
        int länge = satz.length;

        for (char buchtabe : satz) {
            if (buchtabe == 'a' || buchtabe == 'e' || buchtabe == 'i' || buchtabe == 'o' || buchtabe == 'u') {
                länge += 2;
            }
        }
        char[] bSpracheArray = new char[länge];
        int i = 0;
        for (char c : satz) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                bSpracheArray[i] = c;
                i++;
                bSpracheArray[i] = 'b';
                i++;
                bSpracheArray[i] = c;
            } else {
                bSpracheArray[i] = c;
            }
            i++;
        }
       return bSpracheArray;
    }

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("übergebene Zeichenfolge: ");
        String wort= sc.nextLine();
        String ergebnis=  String.valueOf(spiel(wort));
        System.out.println("zurückgelieferte Zeichenfolge: "+ergebnis);
    }
}
