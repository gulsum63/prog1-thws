package prog2;

public class Naehrstoffangaben {
    // verpflichtende Felder
    private final int portionsGroesse;
    private final int anzahlPortionen;

    // optionale Felder
    private final double eiweiss;
    private final double fett;
    private final double kohlenhydrate;
    private final double natrium;

    private Naehrstoffangaben(NaehrstoffangabenBuilder builder) {
        this.portionsGroesse = builder.portionsGroesse;
        this.anzahlPortionen = builder.anzahlPortionen;
        this.eiweiss = builder.eiweiss;
        this.fett = builder.fett;
        this.kohlenhydrate = builder.kohlenhydrate;
        this.natrium = builder.natrium;
    }

    public static class NaehrstoffangabenBuilder {
        private final int portionsGroesse;
        private final int anzahlPortionen;

        private double eiweiss = 0.0;
        private double fett = 0.0;
        private double kohlenhydrate = 0.0;
        private double natrium = 0.0;

        public NaehrstoffangabenBuilder(int portionsGroesse, int anzahlPortionen) {
            this.portionsGroesse = portionsGroesse;
            this.anzahlPortionen = anzahlPortionen;
        }

        public NaehrstoffangabenBuilder withEiweiss(double eiweiss) {
            this.eiweiss = eiweiss;
            return this;
        }

        public NaehrstoffangabenBuilder withFett(double fett) {
            this.fett = fett;
            return this;
        }

        public NaehrstoffangabenBuilder withKohlenhydrate(double kohlenhydrate) {
            this.kohlenhydrate = kohlenhydrate;
            return this;
        }

        public NaehrstoffangabenBuilder withNatrium(double natrium) {
            this.natrium = natrium;
            return this;
        }

        public Naehrstoffangaben build() {
            return new Naehrstoffangaben(this);
        }
    }

    @Override
    public String toString() {
        return  "Portionsgröße: " + portionsGroesse + "\n" +
                "Anzahl Portionen: " + anzahlPortionen + "\n" +
                "Eiweiß: " + eiweiss + "\n" +
                "Fett: " + fett + "\n" +
                "Kohlenhydrate: " + kohlenhydrate + "\n" +
                "Natrium: " + natrium + "\n";
    }
}
