package pertemuan_15;

import java.util.Scanner;


public class tugas3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double kuis  , uts  , uas  ;
        double[] tugas = new double[5];
        double totalTugas = 0, rataTugas, na;
        char tambah;
        String nama, status;

        int jumlahMahasiswa = 0 , jumlahLulus = 0 , jumlahTidakLulus = 0, i;

        do {
            System.out.print("Masukkan nama : ");
            nama = input.nextLine();
            jumlahMahasiswa ++ ;

            do {
                System.out.print("Masukkan nilai kuis : ");
                kuis = input.nextDouble();
                if (kuis < 0  || kuis > 100) {
                    System.out.println("Nilai tidak valid !");
                }
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Masukkan nilai uts : ");
                uts = input.nextDouble();
                if (uts < 0  || uts > 100) {
                    System.out.println("Nilai tidak valid !");
                }
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Masukkan nilai uas : ");
                uas = input.nextDouble();
                if (uas < 0  || uas > 100) {
                    System.out.println("Nilai tidak valid !");
                }
            } while (uas < 0 || uas > 100);

            totalTugas = 0;
            for (int j = 0; j < tugas.length; j++) {
                do {
                    System.out.print("Masukkan nilai tugas "+(1 + j)+ ": ");
                    tugas[j] = input.nextDouble();
                    if (tugas[j] < 0  || tugas[j] > 100) {
                        System.out.println("Nilai tidak valid !");
                    }
                } while (tugas[j] < 0 || tugas[j] > 100);
                totalTugas += tugas[j] ;
            }
            rataTugas = totalTugas / tugas.length;
            System.out.println();
            System.out.println(rataTugas);

            na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            System.out.println(na);

            status = tentukanStatus(na);
            System.out.println(status);
            if (status.equals("LULUS")) {
                jumlahLulus ++;
            }else{
                jumlahTidakLulus ++ ;
            }

            System.out.print("Mau menambah mahasiswa : ");
            tambah = input.next().charAt(0);
            input.nextLine();

        } while (tambah == 'y' || tambah == 'Y');

        System.out.println("===============Rekap=================");
        System.out.println("total mahasiswa adalah             : "+ jumlahMahasiswa);
        System.out.println("total mahasiswa lulus adalah       : "+ jumlahLulus);
        System.out.println("total mahasiswa Tidak lulus adalah : "+ jumlahTidakLulus);

        input.close();
    }
    public static double hitungNilaiAkhir(double kuis , double uts , double uas , double rataTugas) {
        double na = (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas) ;
        return na;
    }

    public static String tentukanStatus(double na) {
        String status = " ";
        if (na > 50) {
            status = "LULUS";
        }else {
            status = "TIDAK LULUS";
        }
        return status;
    }
}
