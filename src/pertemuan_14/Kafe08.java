package pertemuan_14;
import java.util.Scanner;

public class Kafe08 {
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, "+ namaPelanggan+ "!");
        System.out.println(" ===== MENU RESTO KAFE ===== ");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
        
        if (isMember) {
            System.out.println();
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
    }
    
    public static int hitungTotalHargaNoAbsen(int pilihanMenu , int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1 ] * banyakItem;

        return hargaTotal;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalBayar =0;
        String tanmbahMenu;
        Menu("Andi", true);

        do {    
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu <= 0 || pilihanMenu >=7 ) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                int banyakItem = sc.nextInt();
                totalBayar += hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);
            }            
            System.out.print("Apakah anda ingin memesan lagi? y/t :");
            tanmbahMenu = sc.next();
        } while (tanmbahMenu.equalsIgnoreCase("y"));

        System.out.println("Total harga untuk pesanan Akhir Anda adalah : Rp."+totalBayar);
        sc.close();
    }
}
