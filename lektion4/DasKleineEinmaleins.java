package lektion4;

public class DasKleineEinmaleins {
    public static void main(String[] args){
        int n = 1;
        int i = 1;
        for(n=1; n <= 10; n++){
           for(i= 1; i <= 10; i++) {
               System.out.println(n + "x" + i + "=" + n*i );
           }
        }
    }
}
