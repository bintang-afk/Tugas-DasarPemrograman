package pertemuan_14;

public class PengunjungKafe08 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String pengunjung : namaPengunjung) {
            System.out.println("- "+pengunjung);
        }
    }

    public static void main(String[] args) {
        
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);
    }
}
