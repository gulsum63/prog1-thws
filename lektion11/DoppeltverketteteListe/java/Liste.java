package lektion11.DoppeltverketteteListe.java;

public class Liste {
    Personenknoten start;

    public Liste(){
        this.start=null;
    }

    public void sortiertEinfuegen(Personenknoten k) {
        if (start == null) {
            start = k;
            return;
        }
        if (k.getAlter() <= start.getAlter()) {
            k.next = start;
            start.prev = k;
            start = k;
            return;
        }
        Personenknoten temp = start.next;
        Personenknoten oldtemp = start;
        while (temp != null) {
            if (k.getAlter() < temp.getAlter()) {
                temp.prev = k;
                k.next = temp; //k hat den aktuellen Knoten als Nachfolger
                oldtemp.next = k;
                k.prev = oldtemp;
                return;
            } else {
                oldtemp = temp;
                temp = temp.next;
            }
        }
        // If we get here, the new node is the last node
        temp.next = k;
        k.prev = temp;

    }

    public Personenknoten sucheNachname(String nachname) {
        Personenknoten temp = start;
        while (temp != null) {
            if (temp.getNachname().equals(nachname)) {
                return temp;  // Den ersten gefundenen Knoten zurückgeben
            }
            temp = temp.next;
        }
        return null;  // Falls kein Knoten gefunden wurde
    }




}
