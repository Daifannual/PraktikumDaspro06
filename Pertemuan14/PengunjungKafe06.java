package Pertemuan14;

public class PengunjungKafe06 {
static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
        System.out.println();
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(1, tamu);
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");

        System.out.println("Total 1 item: Rp" + hitungTotalBelanja(15000));
        System.out.println("Total 3 item: Rp" + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total 5 item: Rp" + hitungTotalBelanja(15000, 20000, 12000, 10000, 18000));
    }
}
