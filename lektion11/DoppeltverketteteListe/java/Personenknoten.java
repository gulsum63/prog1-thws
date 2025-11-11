package lektion11.DoppeltverketteteListe.java;

public class Personenknoten {
    int alter;
    String nachname;
    Personenknoten next;
    Personenknoten prev;

    public Personenknoten(String nachname, int alter) {
        this.nachname = nachname;
        this.alter = alter;
        this.prev = null;
        this.next = null;
    }
    public String getNachname(){
        return nachname;
    }

    public int getAlter(){
        return alter;
    }
}
