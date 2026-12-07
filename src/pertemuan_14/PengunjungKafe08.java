package pertemuan_14;

public class PengunjungKafe08 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung ) {
        System.out.println("Daftar pengunjung nomor meja : "+nomorMeja);
        for (String nama : namaPengunjung) {
            System.out.println(" -"+nama);
        }
    }

    static int[] hitungTotalBelanja(int... harga) {
        return harga;
    }

    public static void main(String[] args) {
        int nomorMejaPengunjung = 8;
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(nomorMejaPengunjung , tamu);

        int totalBelanja[] = hitungTotalBelanja(1, 3, 5);
        for (int i : totalBelanja) {
            System.out.println(i);
        }
    }
}
