package lektion9;

public class Raum {
  private String kennung;
  private int maxStudenten;
  private boolean belegt ;

          public Raum(String kennung, int maxStudenten, boolean belegt)
          {
              this.kennung=kennung;
              this.maxStudenten=maxStudenten;
              this.belegt=belegt;
          }

          public boolean getBelegt()
          {
              return belegt;
          }
          public void setBelegt(boolean belegt)
          {
              this.belegt=belegt;
          }
          public int getMaxStudenten(){
              return maxStudenten;
          }
          public void setMaxStudenten(int maxStudenten){
              this.maxStudenten=maxStudenten;
          }
          public String getKennung()
          {
              return kennung;
          }
          public boolean isBelegt(){
              return belegt;
          }
          public void setKennung(String kennung)
          {
              this.kennung=kennung;
          }
          public static void main(String[] args){
              Raum raum1 = new Raum("I.2.1",30,false);
              Raum raum2 = new Raum("I.2.15",40,false);

              if(raum1.isBelegt()) System.out.println(raum1.getKennung() + " ist belegt!");
              else System.out.println(raum1.getKennung() + " ist frei und kann belegt werden");

              //I.2.1 als belegt setzen:
            raum1.setBelegt(true);
              if(raum1.isBelegt()) System.out.println(raum1.getKennung() + " ist belegt!");
              else System.out.println(raum1.getKennung() + " ist frei und kann belegt werden");

              if(raum2.isBelegt()) System.out.println(raum2.getKennung() + " ist belegt");
              if(raum2.isBelegt()) System.out.println(raum2.getKennung() + " ist frei und kann belegt werde");

              //Überprüfung auf belegt oder frei besser in eigener Methode
          }
}
