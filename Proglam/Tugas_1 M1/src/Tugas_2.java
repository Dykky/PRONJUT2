import java.util.Scanner;

public class Tugas_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Masukkan sebuah angka positif: ");
            int angka = scanner.nextInt();

            if (angka <= 0) {
                throw new InvalidNumberException("Error: Angka harus positif, tidak boleh nol atau negatif!");
            }

            System.out.println("Inputan valid angka : " + angka + " merupakan angka positif");

        } catch (InvalidNumberException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Input tidak valid. Harus berupa angka!");
        } finally {
            scanner.close();
        }
    }
}
