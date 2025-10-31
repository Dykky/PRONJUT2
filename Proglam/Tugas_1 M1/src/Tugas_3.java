import java.util.Scanner;

public class Tugas_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = scanner.nextLine();

        System.out.print("Masukkan nilai ujian akhir: ");
        int nilaiUjian = scanner.nextInt();

        String status;
        if (nilaiUjian >= 60) {
            status = "Lulus";
        } else {
            status = "Tidak Lulus";
        }

        System.out.println("\nHasil:");
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("Status         : " + status);

        scanner.close();
    }
}
