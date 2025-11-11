package lektion11.DoppeltverketteteListe.java;

import java.util.Scanner;

public class Testbereich {
    public static void main (String [] args){
        Personenknoten p1 = new Personenknoten("Müller", 30);
        Personenknoten p2 = new Personenknoten("Schmidt", 25);
        Personenknoten p3 = new Personenknoten("Meier", 35);
        Personenknoten p4 = new Personenknoten("Schneider", 28);
        Personenknoten p5 = new Personenknoten("Fischer", 22);

        Liste legends = new Liste();
        legends.sortiertEinfuegen(p1);
        legends.sortiertEinfuegen(p2);
        legends.sortiertEinfuegen(p3);
        legends.sortiertEinfuegen(p4);
        legends.sortiertEinfuegen(p5);

        Personenknoten temp = legends.start;
        while (temp!= null) {
            System.out.print("Name: " + temp.getNachname() + " (" + temp.getAlter() + "), ");
            if (temp.next == null) {
                break;
            } else {
                temp = temp.next;
            }
        }
        System.out.println();

        while (temp != null){
            System.out.print("Name: " + temp.getNachname() + " (" + temp.getAlter() + "), ");
            temp = temp.prev;
        }
    }

}
