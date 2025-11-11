package lektion2;

public class KreisUndKugel {
    public static void main(String[] args)
    {
        int r = 2 ;
        final float PI = 3.1415f;
        double Kreisfäche = PI*r*r;
        double Kreisumfang = 2*PI*r;
        double KugelVolume = 4/3*PI*r*r*r;
        System.out.println("volum des Kugel: "+ KugelVolume);

    }
}
