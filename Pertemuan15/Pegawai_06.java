package Pertemuan15;

import java.util.Scanner;

public class Pegawai_06 {

    public static int cariJamTerbanyak(int[] jamPegawai) {
        int max = jamPegawai[0];
        for (int i = 1; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > max) {
                max = jamPegawai[i];
            }
        }
        return max;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nNama pegawai ke-" + (i + 1) + ": ");
            namaPegawai[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("  Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    int inputJam = sc.nextInt();
                    if (inputJam >= 0 && inputJam <= 12) {
                        jamKerja[i][j] = inputJam;
                        break;
                    } else {
                        System.out.println("  Jam tidak valid, ulangi!");
                    }
                }
            }
            sc.nextLine();
        }

        System.out.println("\n=== REKAP JAM KERJA PER PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJamPegawai = 0;
            for (int j = 0; j < 5; j++) {
                totalJamPegawai += jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJamPegawai);

            System.out.println(namaPegawai[i] + " = Total: " + totalJamPegawai 
                + " jam | Terbanyak: " + jamTerbanyak + " jam | Status: " + status);
        }

        System.out.println("\n=== REKAP TOTAL JAM KERJA PER HARI ===");
        int hariTertinggi = 1;
        int maxTotalHari = -1;

        for (int j = 0; j < 5; j++) {
            int totalHari = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                totalHari += jamKerja[i][j];
            }
            System.out.println("Hari " + (j + 1) + ": " + totalHari + " jam");

            if (totalHari > maxTotalHari) {
                maxTotalHari = totalHari;
                hariTertinggi = j + 1;
            }
        }

        System.out.println("Hari dengan total jam kerja tertinggi: Hari " + hariTertinggi 
            + " (" + maxTotalHari + " jam)");

        sc.close();
    }
}