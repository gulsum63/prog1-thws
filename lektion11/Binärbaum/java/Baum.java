package lektion11.Binärbaum.java;

public class Baum {
    Knoten root;

    // Fügt einen neuen Knoten in den Baum ein
    public void einfuegen(Knoten neu) {
        if (root == null) {
            root = neu; // Wenn der Baum leer ist, setze den neuen Knoten als Wurzel
        } else {
            einfuegen(root, neu); // Rekursive Einfüge-Methode aufrufen
        }
    }

    private void einfuegen(Knoten temp, Knoten neu) {
        if (neu.getWort().compareTo(temp.getWort()) < 0) {
            // Neues Wort ist lexikografisch kleiner
            if (temp.left == null) {
                temp.left = neu;
            } else {
                einfuegen(temp.left, neu);
            }
        } else {
            // Neues Wort ist lexikografisch größer oder gleich
            if (temp.right == null) {
                temp.right = neu;
            } else {
                einfuegen(temp.right, neu);
            }
        }
    }

    // Gibt den Baum in In-Order-Traversierung aus
    public void baumAusgeben() {
        if (root != null) {
            baumAusgeben(root);
        } else {
            System.out.println("Der Baum ist leer.");
        }
    }

    private void baumAusgeben(Knoten temp) {
        if (temp.left != null) {
            baumAusgeben(temp.left);
        }
        System.out.println(temp.getWort() + ": " + temp.getBedeutung());
        if (temp.right != null) {
            baumAusgeben(temp.right);
        }
    }

    // Sucht ein Wort im Baum und gibt dessen Bedeutung zurück
    public String search(String wort) {
        String bedeutung = search(root, wort);
        if (bedeutung == null) {
            System.out.println("Wort '" + wort + "' nicht gefunden.");
        }
        return bedeutung;
    }

    private String search(Knoten temp, String wort) {
        if (temp == null) {
            return null; // Wort nicht gefunden
        }

        if (wort.equals(temp.getWort())) {
            return temp.getBedeutung(); // Wort gefunden, Bedeutung zurückgeben
        } else if (wort.compareTo(temp.getWort()) < 0) {
            return search(temp.left, wort); // Links weitersuchen
        } else {
            return search(temp.right, wort); // Rechts weitersuchen
        }
    }
}
