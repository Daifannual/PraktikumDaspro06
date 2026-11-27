package Pertemuan12;

import java.util.Scanner;

public class Tugas2_06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] menu = {
            "Nasi Goreng", "Mie Goreng", "Roti Bakar",
            "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"
        };
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        System.out.println("=== DAFTAR MENU KAFE KAMPUS ===");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i] + " - Rp " + harga[i]);
        }

        System.out.println("\n=== PENCARIAN MENU ===");
        System.out.print("Apakah Anda ingin mencari menu terlebih dahulu? (y/n): ");
        String cariLagi = input.nextLine();

        while (cariLagi.equalsIgnoreCase("y")) {
            System.out.print("Masukkan nama menu yang dicari: ");
            String keyword = input.nextLine();

            int indeksDitemukan = -1;
            for (int i = 0; i < menu.length; i++) {
                if (menu[i].equalsIgnoreCase(keyword)) {
                    indeksDitemukan = i;
                    break;
                }
            }

            if (indeksDitemukan != -1) {
                System.out.println("Menu tersedia: " + menu[indeksDitemukan] + " (Harga: Rp " + harga[indeksDitemukan] + ")");
            } else {
                System.out.println("Maaf, menu \"" + keyword + "\" tidak tersedia.");
            }

            System.out.print("Ingin mencari menu lain? (y/n): ");
            cariLagi = input.nextLine();
        }

        System.out.println("\n=== PEMESANAN MENU ===");
        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int jumlahItem = input.nextInt();
        input.nextLine();

        String[] pesanan = new String[jumlahItem];
        int[] hargaPesanan = new int[jumlahItem];
        int totalBiaya = 0;

        for (int i = 0; i < jumlahItem; i++) {
            System.out.print("Masukkan nama menu pesanan ke-" + (i + 1) + ": ");
            String namaMenu = input.nextLine();

            int indeksMenu = -1;
            for (int j = 0; j < menu.length; j++) {
                if (menu[j].equalsIgnoreCase(namaMenu)) {
                    indeksMenu = j;
                    break;
                }
            }

            if (indeksMenu != -1) {
                pesanan[i] = menu[indeksMenu];
                hargaPesanan[i] = harga[indeksMenu];
                totalBiaya += harga[indeksMenu];
                System.out.println("-> Ditambahkan: " + menu[indeksMenu] + " (Rp " + harga[indeksMenu] + ")");
            } else {
                System.out.println("-> Menu tidak tersedia! Silakan masukkan nama menu yang ada di daftar.");
                i--;
            }
        }

        System.out.println("\n=== STRUK PESANAN KAFE KAMPUS ===");
        for (int i = 0; i < pesanan.length; i++) {
            System.out.println((i + 1) + ". " + pesanan[i] + "\t: Rp " + hargaPesanan[i]);
        }
        System.out.println("-----------------------------------");
        System.out.println("Total Biaya\t: Rp " + totalBiaya);

        input.close();
    }
}
