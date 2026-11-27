package Pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris, kolom, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.println("\nMENU :");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu (1-3): ");
            menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    while (true) {
                        System.out.print("Masukkan nama: ");
                        nama = sc.nextLine();

                        while (true) {
                            System.out.print("Masukkan baris (1-4): ");
                            baris = sc.nextInt();
                            System.out.print("Masukkan kolom (1-2): ");
                            kolom = sc.nextInt();
                            sc.nextLine();

                            // validasi baris / kolom yang tidak valid (pertanyaan 3)
                            if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                                System.out.println("Nomor baris atau kolom tidak tersedia! Silakan masukkan lagi.");
                            } else if (penonton[baris - 1][kolom - 1] != null) {  // validasi baris / kolom yang tidak valid (pertanyaan 4)
                                System.out.println("Kursi sudah terisi oleh " + penonton[baris - 1][kolom - 1] + "! Pilih kursi lain.");
                            } else {
                                penonton[baris - 1][kolom - 1] = nama;
                                break;
                            }
                        }

                        System.out.print("Input penonton lainnya? (y/n): ");
                        pilihan = sc.nextLine();
                        if (pilihan.equalsIgnoreCase("n")) {
                            break;
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n--- Daftar Penonton ---");
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            //placeholder untuk data yang kosong atay null
                            String isiKursi = (penonton[i][j] == null) ? "***" : penonton[i][j];
                            System.out.print(isiKursi + "\t");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Program selesai.");
                    return;

                default:
                    System.out.println("Menu tidak valid!");
            }
        }
    }
}