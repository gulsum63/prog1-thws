package lektion2;

public class PQFormel {
    public static void main(String[] args){
      double p = 4;
      double q = 1;
      double discriminant = (p/2)*(p/2) -q;
      if (discriminant >= 0){
          double x1 = -(p/2) + Math.sqrt(discriminant);
          double x2 = -(p/2) - Math.sqrt(discriminant);

          System.out.println("Brinci kök:" + x1);
          System.out.println("Ikinci kök:" + x2);
      }
      else{
          System.out.println("Gercek kök yoktur,disdriminant negativ olamaz");
      }

    }
}
