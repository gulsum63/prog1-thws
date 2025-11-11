package lektion11.Lottoziehung.java;

public class Lotto {
    public static void main (String[] args){
        Knoten start = null;
        start = new Knoten(1);
        Knoten k;
        k = new Knoten(2);
        start.next=k;
        Knoten temp = start;
        for(int i=3; i<50; i++){
            k=new Knoten(i);
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next=k;
        }

        int[] lottozahlen = new int[6];
        int ziehung;
        Knoten ziel;
        Knoten einsVorZiel;

        for(int i = 0; i<lottozahlen.length; i++){
            einsVorZiel = start;
            ziel = start.next;
            ziehung =(int) (Math.random()*49)+1;
            if (start.getLottozahl() == ziehung) {  // Eğer baştaki sayıyı çekmişsek
                lottozahlen[i] = start.getLottozahl();  // Başlangıç düğümündeki sayıyı kaydet
                start = start.next;  // Başlangıç düğümünü bir sonraki düğüme geçir
            } else {
                einsVorZiel = start;  // "önceki" düğümünü başa ayarlıyoruz
                ziel = start.next;    // "hedef" düğümünü baştakinin bir sonrasına ayarlıyoruz
                while (ziel != null) {
                    if (ziel.getLottozahl() == ziehung) {  // Hedef sayıyı bulduysak
                        lottozahlen[i] = ziel.getLottozahl();  // Sayıyı kaydet
                        einsVorZiel.next = ziel.next;  // Sayıyı listeden çıkar
                        break;  // Döngüyü sonlandır
                    }
                    einsVorZiel = ziel;  // Eğer sayıyı bulamadık, bir sonraki düğüme geç
                    ziel = ziel.next;
                }
            }


        }

        sort(lottozahlen);
        for (int i = 0; i<lottozahlen.length; i++){
            System.out.println(lottozahlen[i]);
        }
    }
    public static void sort(int[] array){
        int puffer;
        for (int i = 1; i<array.length;i++){
            if (array[i-1] > array[i]){
                puffer = array[i-1];
                array[i-1] = array[i];
                array[i] = puffer;
                i = 0;
            }
        }
    }

}
