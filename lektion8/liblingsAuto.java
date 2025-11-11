package lektion8;

public class liblingsAuto {
    public static void main (String[] args)
    {
        Auto[] autos = new Auto[3];

        autos[0] = new Auto();
        autos[0].marke= "Audi";
        autos[0].hubraum= 1000;
        autos[0].farbe= "Schwartz";
        autos[0].typ ="Cabrio";

        autos[1] = new Auto();
        autos[1].marke= "Mercedes";
        autos[1].hubraum= 2000;
        autos[1].farbe= "Schwartz";
        autos[1].typ ="Limousine";

        autos[2] = new Auto();
        autos[2].marke= "BMV";
        autos[2].hubraum= 3000;
        autos[2].farbe= "Grau";
        autos[2].typ ="SUV";

        Auto groesstesHubraumAuto = autos[0];
        for (int i = 1; i < autos.length; i++) {
            if (autos[i].hubraum > groesstesHubraumAuto.hubraum) {
                groesstesHubraumAuto = autos[i];
            }
        }
        System.out.println("Das Auto mit dem größten Hubraum: " );
        groesstesHubraumAuto.anzeigen();


    }
}
