package Pertemuan14;

import java.util.Scanner;

public class Kafe06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nama pelanggan: ");
        String nama = sc.nextLine();

        System.out.print("Apakah member? (y/n): ");
        String statusMember = sc.nextLine();
        boolean isMember = statusMember.equalsIgnoreCase("y");

        System.out.print("Masukkan jam kunjung (0-24): ");
        int jamKunjung = sc.nextInt();

        System.out.println();
        Menu(nama, isMember, jamKunjung);

        int totalKeseluruhan = 0;
        String pesanLagi;

        do {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                int banyakItem = sc.nextInt();
                totalKeseluruhan += hitungTotalHarga06(pilihanMenu, banyakItem);
            }

            sc.nextLine();
            System.out.print("Apakah ingin memesan menu lain? (y/n): ");
            pesanLagi = sc.nextLine();
        } while (pesanLagi.equalsIgnoreCase("y"));

        System.out.print("MAsukkan kode promo (ketik - jika tidak ada): ");
        String kodePromo = sc.nextLine();

        int besarDiskon = hitungDiskon(totalKeseluruhan, kodePromo, isMember);
        int totalBayar = totalKeseluruhan - besarDiskon;

        System.out.println("\nTotal harga pesanan : Rp " + totalKeseluruhan);
        System.out.println("Besar diskon        : Rp " + besarDiskon);
        System.out.println("Total harus dibayar : Rp " + totalBayar);
    }

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("====== MENU RESTO KAFE ======");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("=============================");
        System.out.println("Silahkan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga06(int pilihanMenu, int banyakItem) {
        int[] hargaItems = { 15000, 20000, 22000, 12000, 10000, 18000 };

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskonPromo = 0;

        if (kodePromo.equals("DISKON50")) {
            diskonPromo = total * 50 / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskonPromo = total * 30 / 100;
        } else {
            System.out.println("Kode promo invalid");
        }

        int diskonMember = isMember ? (total * 10 / 100) : 0;

        return diskonPromo + diskonMember;
    }
}