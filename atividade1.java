package atividade1;


import java.util.Scanner;

public class atividade1 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        double[] notas = new double[8];

        // Recebe as 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Calcula médias bimestrais (2 notas por bimestre)
        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Calcula médias semestrais (2 bimestres por semestre)
        double[] mediasSemestrais = new double[2];
        mediasSemestrais[0] = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        mediasSemestrais[1] = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Calcula média final anual
        double mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Exibe os resultados
        System.out.println("\n--- Resultados ---");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Média %dº Bimestre: %.2f\n", (i + 1), mediasBimestrais[i]);
        }

        System.out.printf("Média 1º Semestre: %.2f\n", mediasSemestrais[0]);
        System.out.printf("Média 2º Semestre: %.2f\n", mediasSemestrais[1]);
        System.out.printf("Média Final Anual: %.2f\n", mediaFinal);

        scanner.close();
    }
}