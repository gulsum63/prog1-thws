package lektion7;

public class Lottoziehung {
    public static void main(String[] args){
        int lotto[] = new int [6];
        int i=0;
        while(i<6){
            int zahl= (int) (Math.random()*49)+1;

            boolean doppelt=false;
            for(int j=0; j<i; j++){
                if(lotto[j]==zahl){
                    doppelt = true;
                    break;
                }
            }
            //Wenn die Zahl nich doppelt ist, füge sie zum Array hinzu
            if(!doppelt){
                lotto[i] = zahl;
                i++;
            }
        }

       for(int n=0; i<6; n++) {
           for(int m=n+1; m<6; m++){
               if(lotto[n]>lotto[m]){
                   int a = lotto[n];
                   lotto[n]= lotto[m];
                   lotto[m]=a;
           }
        }
       }
       System.out.println("Gezogene Lottozahlen (sortiert): ");
       for(int num:lotto){
           System.out.print(num + " ");
       }
    }
}
