package pertemuan_14;

//import java.util.Scanner;

public class HitungBalok08 {

    static int hitungLuas(int pjg , int lb) {
        int Luas = pjg *  lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a , int b) {
        int volume = hitungLuas(a, b)* tinggi;
        return volume;
    }
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        // Balok 1: p=4, l=3, t=5
        System.out.println("Balok 1");
        System.out.println("Luas permukaan: " + hitungLuasPermukaanBalok(4, 3, 5));
        System.out.println("Volume: " + hitungVolume(5, 4, 3));

        // Balok 2: p=2, l=2, t=2
        System.out.println("Balok 2");
        System.out.println("Luas permukaan: " + hitungLuasPermukaanBalok(2, 2, 2));
        System.out.println("Volume: " + hitungVolume(2, 2, 2));

        // Balok 3: p=6, l=2, t=3
        System.out.println("Balok 3");
        System.out.println("Luas permukaan: " + hitungLuasPermukaanBalok(6, 2, 3));
        System.out.println("Volume: " + hitungVolume(3, 6, 2));
    }
}
