package pertemuan_13;

import java.util.Scanner;

public class Tugas108 {

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double rataResponden=0;
        double rataPertanyaan;
        double rataKeseluruhan;
        double totalSurvey =0;
        int jmlResponden = 10;
        int jmlPertanyaan = 6 ;
        double dataSurvey[][] = new double[jmlResponden][jmlPertanyaan];

        for (int i = 0; i < jmlResponden; i++) {
            System.out.println("====Responden ke "+(i+1)+"====\n");
            for (int j = 0; j < jmlPertanyaan; j++) {
                do {
                    System.out.print("Masukkan data survey ke "+(j+1)+" : ");
                    dataSurvey[i][j] = input.nextDouble();
                    if (dataSurvey[i][j] < 1 || dataSurvey[i][j] > 5) {
                        System.out.println("Input tidak valid masukkan ulang !");
                    }
                } while (dataSurvey[i][j] < 1 || dataSurvey[i][j] > 5);
            }
            System.out.println();
        }

        for (int i = 0; i < jmlResponden; i++) {
            totalSurvey = 0;
            for (int j = 0; j < jmlPertanyaan; j++) {
                totalSurvey += dataSurvey[i][j];
            }
            rataResponden = totalSurvey / jmlPertanyaan;
            System.out.println("Rata rata responden "+(1+i) +" adalah : "+rataResponden);
        }
        System.out.println("====================");
        
        for (int i = 0; i < jmlPertanyaan; i++) {
            totalSurvey = 0;
            for (int j = 0; j < jmlResponden; j++) {
                totalSurvey += dataSurvey[j][i];
            }
            rataPertanyaan = totalSurvey / jmlResponden;
            System.out.println("Nilai rata rata pertanyaan ke "+(i+1) +" : "+rataPertanyaan);
        }
        
        totalSurvey = 0;
        for (int i = 0; i < jmlResponden; i++) {
            for (int j = 0; j < jmlPertanyaan; j++) {
                totalSurvey += dataSurvey[i][j];
            }
        }
        rataKeseluruhan = totalSurvey / (jmlResponden * jmlPertanyaan);
        System.out.println("====================");
        System.out.println("Nilai rata rata keseluruhan adalah : "+rataKeseluruhan);

        input.close();
    }
}
