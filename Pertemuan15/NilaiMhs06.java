package Pertemuan15;

import java.util.Scanner;

public class NilaiMhs06 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static double inputNilaiValid(Scanner sc, String label) {
        double nilai;
        while (true) {
            System.out.print(label + " (0-100): ");
            nilai = sc.nextDouble();
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            }
            System.out.println("Nilai tidak valid! Masukkan angka 0-100.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lanjut;

        System.out.println("=== REKAP NILAI AKHIR MAHASISWA ===");

        do {
            System.out.print("\nNama Mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilaiValid(sc, "Nilai Kuis");
            double uts = inputNilaiValid(sc, "Nilai UTS");
            double uas = inputNilaiValid(sc, "Nilai UAS");

            double[] nilaiTugas = new double[5];
            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                nilaiTugas[i] = inputNilaiValid(sc, "Nilai Tugas ke-" + (i + 1));
                totalTugas += nilaiTugas[i];
            }
            double rataTugas = totalTugas / 5.0;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.printf("%s | Nilai Akhir: %.2f | Status: %s\n", nama, na, status);

            sc.nextLine();
            System.out.print("Tambah mahasiswa? (y/t): ");
            lanjut = sc.nextLine();

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\n=== RINGKASAN KELAS ===");
        System.out.println("Jumlah mahasiswa : " + jumlahMahasiswa);
        System.out.println("Jumlah lulus : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);

        sc.close();
    }
}
