package pertemuan_14;
import java.util.Scanner;

public class Kafe08 {
    
    
    static Scanner input = new Scanner(System.in);
    
    public static void Menu(String namaPelanggan, String isMember,int jamKunjung) {
        System.out.println("Selamat datang, "+ namaPelanggan+ "!");
        
        if (isMember.equalsIgnoreCase("y")) {
            System.out.println();
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <=16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
            System.out.println();
        }
        
        System.out.println(" ===== MENU RESTO KAFE ===== ");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
    public static void main(String[] args) {
        System.out.print("Masukkan nama pelanggan : ");
        String namaPelanggan = input.nextLine();
        System.out.print("Masukkan jam berapa pelanggan datang : ");
        int jamKunjung = input.nextInt();
        input.nextLine();
        System.out.print("Apakah member (y/t): ");
        String isMember = input.nextLine();
        
        Menu(namaPelanggan, isMember, jamKunjung);

    }
}
