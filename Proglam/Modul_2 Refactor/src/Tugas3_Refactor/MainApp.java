package Tugas3_Refactor;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        KeuanganManager manager = new KeuanganManager();
        int pilihan;

        do {
            TampilkanMenu();
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    prosesDeskripsi(input, manager);
                    break;

                case 2:
                    manager.tampilkanCatatan();
                    break;

                case 3:
                    manager.tampilkanCatatan();
                    NomorCatatan(input, manager);
                    break;

                case 4:
                    System.out.printf("Total saldo saat ini: Rp %.2f%n", manager.hitungSaldo());
                    break;

                case 5:
                    System.out.println("Terima kasih telah menggunakan sistem ini!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
            }

        } while (pilihan != 5);

        input.close();
    }

    private static void NomorCatatan(Scanner input, KeuanganManager manager) {
        System.out.print("Masukkan nomor catatan yang ingin dihapus: ");
        int index = input.nextInt();
        input.nextLine();
        manager.hapusCatatan(index - 1);
    }

    private static void prosesDeskripsi(Scanner input, KeuanganManager manager) {
        System.out.print("Masukkan deskripsi: ");
        String deskripsi = input.nextLine();
        System.out.print("Masukkan jumlah (gunakan - untuk pengeluaran): ");
        double jumlah = input.nextDouble();
        input.nextLine();
        manager.tambahCatatan(new CatatanKeuangan(deskripsi, jumlah));
    }

    private static void TampilkanMenu() {
        System.out.println("\n=== SISTEM CATATAN KEUANGAN HARIAN ===");
        System.out.println("1. Tambah Catatan");
        System.out.println("2. Lihat Semua Catatan");
        System.out.println("3. Hapus Catatan");
        System.out.println("4. Lihat Total Saldo");
        System.out.println("5. Keluar");
        System.out.print("Pilih menu: ");
    }
}
