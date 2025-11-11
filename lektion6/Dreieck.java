package lektion6;

import java.util.Scanner;

public class Dreieck {
    public static void sterne(int zahl) {
        // Her satırı döngüyle çizdiriyoruz
        for (int i = 1; i <= zahl; i++) {
            // Boşlukları yazdır (zahl - i kadar)
            for (int j = 1; j <= (zahl - i); j++) {
                System.out.print(" ");
            }
            // Yıldızları yazdır (i kadar)
            for (int k = 1; k <= i; k++) {
                System.out.print("* ");
            }
            // Satırı tamamladığında yeni satıra geç
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Geben Sie bitte eine Zahl ein: ");
        int zahl = sc.nextInt();

        // Üçgeni çizdir
        sterne(zahl);
    }
}
//void bir metot türüdür ve bu metot hiçbir değer döndürmez. Yani, işlem yapar ama sonucunu geri döndürmez
//Her satırda yıldızları ortalamak için:
//
//Boşluklar: Her satırda, yazılacak olan yıldızlardan önce boşluk bırakmamız gerekiyor. Boşluk sayısı, satır ilerledikçe azalır.
//Yıldızlar: Yıldızların arasında boşluklar olacak. Ancak bu boşluklar, yıldızları sola yaslamıyor; yıldızların sayısını her satırda artırarak üçgen şekli veriyoruz.
//Buradaki en önemli nokta, her satırda yıldızlar arasında bir boşluk bırakmamız. Bu yüzden, yıldızdan önce bıraktığımız boşluklar doğru hesaplanmalı.

