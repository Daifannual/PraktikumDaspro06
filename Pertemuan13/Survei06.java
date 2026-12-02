package Pertemuan13;

import java.util.Scanner;

public class Survei06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] survei = new int[10][6];
        int totalResponden, totalPertanyaan, totalKeseluruhan;
        double rataResponden, rataPertanyaan, rataKeseluruhan;

        for (int i = 0; i < 10; i++) {
            System.out.println("Input hasil survei responden ke-" + (i + 1) + " (skala 1-5):");
            for (int j = 0; j < 6; j++) {
                System.out.print("  Pertanyaan ke-" + (j + 1) + ": ");
                survei[i][j] = sc.nextInt();
            }
        }

        System.out.println("\n==========================================");
        for (int i = 0; i < 10; i++) {
            totalResponden = 0;
            for (int j = 0; j < 6; j++) {
                totalResponden = totalResponden + survei[i][j];
            }
            rataResponden = totalResponden / 6.0;
            System.out.println("Rata-rata Responden ke-" + (i + 1) + ": " + rataResponden);
        }

        System.out.println("\n==========================================");
        for (int j = 0; j < 6; j++) {
            totalPertanyaan = 0;
            for (int i = 0; i < 10; i++) {
                totalPertanyaan = totalPertanyaan + survei[i][j];
            }
            rataPertanyaan = totalPertanyaan / 10.0;
            System.out.println("Rata-rata Pertanyaan ke-" + (j + 1) + ": " + rataPertanyaan);
        }

        System.out.println("\n==========================================");
        totalKeseluruhan = 0;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 6; j++) {
                totalKeseluruhan = totalKeseluruhan + survei[i][j];
            }
        }
        rataKeseluruhan = totalKeseluruhan / 60.0;
        System.out.println("Rata-rata Keseluruhan: " + rataKeseluruhan);

        sc.close();
    }
}
