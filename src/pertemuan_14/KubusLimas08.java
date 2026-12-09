package pertemuan_14;
import java.util.Scanner;

public class KubusLimas08 {

    static int luasPersegi(int s) {
        return s * s;
    }

    static int volumeKubus(int s) {
        return s * s * s;
    }

    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    static double volumeLimasPersegi(int s, int t) {
        return (double) luasPersegi(s) * t / 3;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU PERHITUNGAN ===");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan Kubus");
            System.out.println("4. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1: {
                    System.out.print("Masukkan sisi (s): ");
                    int s = input.nextInt();
                    System.out.println("Luas persegi = " + luasPersegi(s));
                    break;
                }
                case 2: {
                    System.out.print("Masukkan sisi (s): ");
                    int s = input.nextInt();
                    System.out.println("Volume kubus = " + volumeKubus(s));
                    break;
                }
                case 3: {
                    System.out.print("Masukkan sisi (s): ");
                    int s = input.nextInt();
                    System.out.println("Luas permukaan kubus = " + luasPermukaanKubus(s));
                    break;
                }
                case 4: {
                    System.out.print("Masukkan sisi alas (s): ");
                    int s = input.nextInt();
                    System.out.print("Masukkan tinggi (t): ");
                    int t = input.nextInt();
                    System.out.printf("Volume limas persegi = %.2f%n", volumeLimasPersegi(s, t));
                    break;
                }
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
            }
        } while (pilihan != 0);

        input.close();
    }
}