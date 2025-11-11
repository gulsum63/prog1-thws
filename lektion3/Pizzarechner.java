package lektion3;

public class Pizzarechner {
    public static void main (String[] args){
        int durchmessern1 = 26 ;
        int durchmessern2 = 28;
        int durchmessern3 = 30;

        double pizza1preis= 10;
        double pizza2preis= 15;
        double pizza3preis= 12;

        System.out.println("Pizza 1 Durchmesser " + durchmessern1 + " , Preis " + pizza1preis);
        System.out.println("Pizza 2 Durchmesser " + durchmessern2 + " , Preis " + pizza2preis);
        System.out.println("Pizza 3 Durchmesser " + durchmessern3 + " , Preis " + pizza3preis);

        double Fächer1 = 1/2 * Math. PI * durchmessern1 * durchmessern1;
        double Fächer2 = 1/2 * Math. PI * durchmessern2 * durchmessern2;
        double Fächer3 = 1/2 * Math. PI * durchmessern3 * durchmessern3;

        double groseDuchPreis1 = Fächer1 / pizza1preis;
        double groseDuchPreis2 = Fächer2 / pizza2preis;
        double groseDuchPreis3 = Fächer3 / pizza3preis;

        if ((groseDuchPreis1 > groseDuchPreis2) && (groseDuchPreis1 > groseDuchPreis3)){
            System.out.println(" 1. Pizzer ist mehr sinvoll");
        }
        else if ((groseDuchPreis2 > groseDuchPreis1) && (groseDuchPreis2 > groseDuchPreis3))
    {
            System.out.println(" 2. Pizzer ist mehr sinvoll");
        }
        else{
            System.out.println(" 3. Pizzer ist mehr sinvoll");

        }



    }
}
