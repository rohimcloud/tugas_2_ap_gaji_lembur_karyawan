import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class GajiLemburKaryawan {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            Locale id = Locale.forLanguageTag("id-ID");
            NumberFormat rupiah = NumberFormat.getCurrencyInstance(id);

        // ===== 1) Input =====
        System.out.print("Masukkan Golongan (A/B/C): ");
        String gol = input.nextLine().trim().toUpperCase();

        System.out.print("Masukkan Jam Lembur (>= 0): ");
        int jamLembur;
        if (input.hasNextInt()) {
            jamLembur = input.nextInt();
        } else {
            System.out.println("Input jam lembur harus berupa angka bulat.");
            input.close();
            return;
        }

        if (jamLembur < 0) {
            System.out.println("Jam lembur tidak boleh negatif.");
            input.close();
            return;
        }

        // ===== 2) Tentukan gaji pokok berdasarkan golongan =====
        double gajiPokok;
        switch (gol) {
            case "A":
                gajiPokok = 5_000_000;
                break;
            case "B":
                gajiPokok = 6_500_000;
                break;
            case "C":
                gajiPokok = 9_500_000;
                break;
            default:
                System.out.println("Golongan tidak valid. Gunakan A, B, atau C.");
                input.close();
                return;
        }

        // ===== 3) Tentukan persen lembur berdasarkan jam lembur =====
        // Catatan: persen yang dipakai adalah TOTAL untuk jumlah jam tsb (bukan per-jam dikalikan jam).
        double persenLembur;
        if (jamLembur == 0) {
            persenLembur = 0.0;          // Tidak lembur
        } else if (jamLembur == 1) {
            persenLembur = 0.30;         // 30%
        } else if (jamLembur == 2) {
            persenLembur = 0.32;         // 32%
        } else if (jamLembur == 3) {
            persenLembur = 0.34;         // 34%
        } else if (jamLembur == 4) {
            persenLembur = 0.36;         // 36%
        } else { // jamLembur >= 5
            persenLembur = 0.38;         // 38%
        }

        // ===== 4) Hitung gaji lembur & total penghasilan =====
        double gajiLembur = gajiPokok * persenLembur;
        double totalPenghasilan = gajiPokok + gajiLembur;

        // ===== 5) Output =====
        System.out.println("\n=========== RINCIAN PENGHASILAN ===========");
        System.out.println("Golongan                : " + gol);
        System.out.println("Gaji Pokok              : " + rupiah.format(gajiPokok));
        System.out.println("Jam Lembur              : " + jamLembur + " jam");
        System.out.println("Persentase Lembur       : " + (int)(persenLembur * 100) + " %");
        System.out.println("Gaji Lembur             : " + rupiah.format(gajiLembur));
        System.out.println("--------------------------------------------");
        System.out.println("TOTAL PENGHASILAN       : " + rupiah.format(totalPenghasilan));
        System.out.println("============================================");

        }
    }
}
