package MherDimizyonaeleArray;

public class PolynomN {
        private double[] koeffizienten;

        public PolynomN(double... koeffizienten) {
            this.koeffizienten = koeffizienten;
        }

        public double berechneAnDerStelleX(double x) {
            double ergebnis = 0;
            double xPotenz = 1; // x^0 = 1
            for (int i = koeffizienten.length - 1; i >= 0; i--) {
                ergebnis += koeffizienten[i] * xPotenz;
                xPotenz *= x; // Ersetzt Math.pow(x, i)
            }
            return ergebnis;
        }

        public PolynomN leiteAb() {
            if (koeffizienten.length == 1) return new PolynomN(0);
            double[] neueKoeff = new double[koeffizienten.length - 1];
            for (int i = 1; i < koeffizienten.length; i++) {
                neueKoeff[i - 1] = koeffizienten[i] * i;
            }
            return new PolynomN(neueKoeff);
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (int i = koeffizienten.length - 1; i >= 0; i--) {
                if (koeffizienten[i] != 0) {
                    if (sb.length() > 0) sb.append(" + ");
                    sb.append(koeffizienten[i]);
                    if (i > 0) sb.append("x");
                    if (i > 1) sb.append("^").append(i);
                }
            }
            return sb.toString();
        }

        public static void main(String[] args) {
            PolynomN p = new PolynomN(-8.0, 1.3, 4.0, 1.5);
            System.out.println("Polynom: " + p);
            System.out.println("Wert an x=2: " + p.berechneAnDerStelleX(2));
            System.out.println("Ableitung: " + p.leiteAb());
        }
    }
