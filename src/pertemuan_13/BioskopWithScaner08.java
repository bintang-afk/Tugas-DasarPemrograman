package pertemuan_13;

import java.util.Scanner;
public class BioskopWithScaner08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int baris, kolom;
        String nama;
        int pilih;
        String[][] penonton = new String[4][2];

        while (true) {

            System.out.println("====Menu====");
            System.out.println("1. Input data penonton ");
            System.out.println("2. Tampilkan daftar penonton ");
            System.out.println("3. Exit");
            System.out.println("============");
            
            System.out.print("Pilih mana ? : ");
            pilih = sc.nextInt();

            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Masukkan nama : ");
                    nama = sc.nextLine();
                    System.out.print("Masukkan baris : ");
                    baris = sc.nextInt();
                    System.out.print("Masukkan kolom : ");
                    kolom = sc.nextInt();
                    sc.nextLine();
                    
                    if (baris < 1  || baris > penonton.length || kolom < 1 || kolom > penonton[baris - 1].length) {
                        System.out.println("Baris/kolom tidak tersedia");
                    }  else if (penonton[baris - 1][kolom - 1] != null) {
                        System.out.println("Kursi sudah terisi, pilih yang lain!");
                        continue;
                    } else {
                        penonton[baris - 1][kolom - 1] = nama;
                        System.out.println("Data penonton berhasil disimpan.");
                    }
                    penonton[baris-1][kolom-1] = nama;
                    break;
                case 2:
                    
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            System.out.print((penonton[i][j] == null ? "***\t" : penonton[i][j] + "\t"));
                        }
                        System.out.println();
                    }

                    break;
                case 3 :
                    System.out.println("Terima kasih, program selesai.");
                    sc.close();
                    return ;
                default:
                    System.out.println("input tidak valid");
                    break;
            }
        }
    }
}