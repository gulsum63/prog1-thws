package lektion2;
import java.time.LocalTime;
public class Uhrzeit {
    public static void main(String[] args) {
        int stunden = 12;
        int minuten = 30;
        int sekunden = 0;

        int sekundenSeitMitternacht = (stunden*3600) + (minuten*60) + sekunden;
        System.out.println("Sekunde seit Mitternacht:" + sekundenSeitMitternacht);

        int totalSekundenProTag = 24* 3600;
        int verbleibendeSekunde = totalSekundenProTag - sekundenSeitMitternacht;
        System.out.println("verbleibende Sekunde:" + verbleibendeSekunde);

        double ProzentDesTagVergangen = (sekundenSeitMitternacht / (double) totalSekundenProTag) * 100 ;
        System.out.println("wie viel Prozent des Tages schon vergangen :" + ProzentDesTagVergangen);

        LocalTime jetzt = LocalTime.now();

        int Stunden = jetzt.getHour();
        int Minuten = jetzt.getMinute();
        int Sekunden= jetzt.getSecond();

        System.out.println("Aktuelle Uhrzeit:" + Stunden + ":" + Minuten + ":" + Sekunden);


    }





}

