package prog2;

public class Main {
    public static void main(String[] args) {
        Naehrstoffangaben angaben = new Naehrstoffangaben.NaehrstoffangabenBuilder(200, 3)
                .withEiweiss(25.0)
                .withFett(12.0)
                .withKohlenhydrate(4.8)
                .withNatrium(0.9)
                .build();

        System.out.println(angaben);
    }
}


