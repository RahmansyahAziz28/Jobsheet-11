

import java.util.Scanner;

public class tugas1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] response = new int[10][6];
        double[] responseAvg = new double[10];
        double[] questionAvg = new double[6];

        double totalAll = 0;

        for (int i = 0; i < response.length; i++) {
            double totalResponse = 0;

            int j = 0;
            while (j < 6) {
                System.out.print("Jawaban pertanyaan ke-" + (j + 1) + " responden ke-" + (i + 1) + " (1-5): ");
                int answer = sc.nextInt();

                if (answer < 1 || answer > 5) {
                    System.out.println("Nilai yang dimasukkan tidak valid, silakan masukkan lagi.");
                } else {
                    response[i][j] = answer;
                    totalResponse += answer;
                    totalAll += answer;
                    j++;
                }
            }

            responseAvg[i] = totalResponse / 6;
            System.out.println("Rata-rata responden ke-" + (i + 1) + " adalah " + responseAvg[i]);
            System.out.println();
        }

        for (int j = 0; j < 6; j++) {
            double totalPerQuestion = 0;
            for (int i = 0; i < response.length; i++) {
                totalPerQuestion += response[i][j];
            }
            questionAvg[j] = totalPerQuestion / response.length;
            System.out.println("Rata-rata pertanyaan ke-" + (j + 1) + " adalah " + questionAvg[j]);
        }

        double overallAverage = totalAll / (response.length * 6);
        System.out.println("\nRata-rata semua pertanyaan adalah " + overallAverage);
    }
}