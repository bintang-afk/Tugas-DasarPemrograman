package pertemuan_15;
import java.util.Scanner;

public class Pegawai_08 {

    public static int cariJamTerbanyak(int[] jamPegawai) {
        int terbanyak = jamPegawai[0];
        for (int idx = 1; idx < jamPegawai.length; idx++) {
            if (jamPegawai[idx] > terbanyak) {
                terbanyak = jamPegawai[idx];
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = scanner.nextInt();
        scanner.nextLine(); 

        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5];
        int[] totalHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("Masukkan nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = scanner.nextLine();

            int totalJamPegawai = 0;
            for (int j = 0; j < 5; j++) {
                int inputJam;
                while (true) {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    inputJam = scanner.nextInt();
                    if (inputJam >= 0 && inputJam <= 12) {
                        break;
                    }
                    System.out.println("Jam tidak valid, ulangi!");
                }

                jam[i][j] = inputJam;
                totalJamPegawai += inputJam;
                totalHari[j] += inputJam;
            }
            scanner.nextLine(); 

            int jamTerbanyak = cariJamTerbanyak(jam[i]);
            String statusLembur = tentukanStatusLembur(totalJamPegawai);

            System.out.println("-> " + nama[i]
                    + " | Total: " + totalJamPegawai + " jam"
                    + " | Terbanyak sehari: " + jamTerbanyak + " jam"
                    + " | Status: " + statusLembur);
        }

        int hariTertinggiIdx = 0;
        for (int k = 1; k < 5; k++) {
            if (totalHari[k] > totalHari[hariTertinggiIdx]) {
                hariTertinggiIdx = k;
            }
        }

        System.out.println("\n=== Rekap Total Jam Kerja per Hari ===");
        for (int h = 0; h < 5; h++) {
            System.out.println("Hari ke-" + (h + 1) + ": " + totalHari[h] + " jam");
        }
        System.out.println("Hari dengan total jam kerja tertinggi: Hari ke-" + (hariTertinggiIdx + 1));

        scanner.close();
    }
}