package lektion3;

public class Würfelwurt {
    public static void main (String[] args){
        int x = (int) (Math.random()*6) + 1;
        if (x == 1){
            System.out.println("Eins gewürfelt");
        }
        else if(x==2){
            System.out.println("Zwei gewürfelt");
        }
        else if(x==3){
            System.out.println("Drei gewürfelt");
        }
        else if(x==4){
            System.out.println("Vier gewürfelt");
        }
        else if (x==5){
            System.out.println("Fünf gewürfelt");
        }
        else{
            System.out.println("secks gewürfelt");
        }
    }

}
