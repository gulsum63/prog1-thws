package MherDimizyonaeleArray;

// Klasse für ein Polynom dritten Grades
class Polynom3 {
    private double a, b, c, d;

    public Polynom3(double a, double b, double c, double d) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }

    public double berechneAnDerStelleX(double x) {
        return (a * x * x * x) + (b * x * x) + (c * x) + d;
    }

    public Polynom3 leiteAb() {
        return new Polynom3(0, 3 * a, 2 * b, c);
    }

    @Override
    public String toString() {
        String result = "";
        if (a != 0) result += a + "x^3 ";
        if (b != 0) result += (b > 0 ? "+ " : "- ") + b + "x^2 ";
        if (c != 0) result += (c > 0 ? "+ " : "- ") + c + "x ";
        if (d != 0) result += (d > 0 ? "+ " : "- ") + d;
        return result.trim();
    }

    public static void main(String[] args) {
        Polynom3 p = new Polynom3(1.5, 4.0, 1.3, -8.0);
        System.out.println("Polynom: " + p);
        System.out.println("Wert an x=2: " + p.berechneAnDerStelleX(2));
        System.out.println("Ableitung: " + p.leiteAb());
    }
}