package lektion7;

public class EuroStück {
    public static void main(String[] args) {
                int simulations = 10000; // Simülasyon sayısı
                int countS3 = 0; // Schublade 3'te Euro sayısı

                for (int i = 0; i < simulations; i++) {
                    // Euro'nun Schreibtisch'te olup olmadığını belirle
                    boolean euroPresent = Math.random() < 0.5; // %50 olasılık

                    if (euroPresent) {
                        // Euro'nun hangi Schublade'de olduğunu belirle
                        int schublade = (int) (Math.random() * 3); // 0, 1 veya 2

                        // Eğer Euro Schublade 3'te ise sayacı artır
                        if (schublade == 2) { // 2, Schublade 3'ü temsil ediyor
                            countS3++;
                        }
                    }
                }

                // Sonuç hesaplama
                double probabilityS3 = (double) countS3 / simulations * 100;
                System.out.printf("Wahrscheinlichkeit, dass sich der Euro im Schublade 3 befindet: %.2f%%\n", probabilityS3);
            }
        }
