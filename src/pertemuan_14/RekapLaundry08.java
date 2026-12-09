package pertemuan_14;
import java.util.Scanner;

public class RekapLaundry08 {

    static Scanner input = new Scanner(System.in);

    static int bacaInt(String pesan) {
        System.out.print(pesan);
        return Integer.parseInt(input.nextLine().trim());
    }

    static int lebarNama(String[] layanan) {
        int lebar = "Layanan".length();
        for (String nama : layanan) {
            lebar = Math.max(lebar, nama.length());
        }
        return lebar + 2;
    }

    static void inputLayanan(String[] layanan, int[] harga) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = input.nextLine().trim();
            harga[i] = bacaInt("Harga per kg untuk " + layanan[i] + " (Rp): ");
        }
    }

    static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = bacaInt("  Berat cucian " + hari[j] + " (kg): ");
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        int lebar = lebarNama(layanan);
        String fmtNama = "%-" + lebar + "s";

        System.out.println("\n=== Rekap Berat Cucian (kg) ===");
        System.out.printf(fmtNama + " %-10s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%11s", h);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf(fmtNama + " %-10d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%11d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static int totalPerHari(int[][] data, int idxHari) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i][idxHari];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        for (int j = 1; j < data[0].length; j++) {
            if (totalPerHari(data, j) > totalPerHari(data, idxMax)) {
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        String fmtNama = "%-" + lebarNama(layanan) + "s";
        long totalPendapatan = 0;

        System.out.println("\n=== Pendapatan per Layanan ===");
        for (int i = 0; i < data.length; i++) {
            long pendapatan = (long) totalPerLayanan(data, i) * harga[i];
            totalPendapatan += pendapatan;
            System.out.printf(fmtNama + " : Rp%d%n", layanan[i], pendapatan);
        }
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        int jumlahLayanan = bacaInt("Masukkan jumlah layanan: ");
        int jumlahHari = bacaInt("Masukkan jumlah hari: ");

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan jumlah hari harus lebih dari 0.");
            return;
        }

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        String[] hari = new String[jumlahHari];
        for (int j = 0; j < jumlahHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        int[][] data = new int[jumlahLayanan][jumlahHari];

        System.out.println();
        inputLayanan(layanan, harga);
        inputData(data, layanan, hari);
        tampilTabel(data, layanan, harga, hari);

        System.out.println("\n=== Total Berat per Layanan ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        tampilLayananTertinggi(data, layanan);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari]
                + " (" + totalPerHari(data, idxHari) + " kg)");

        tampilPendapatan(data, layanan, harga);

        input.close();
    }
}