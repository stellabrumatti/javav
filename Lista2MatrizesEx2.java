package vetores;

import java.util.Locale;
import java.util.Scanner;

public class Lista2MatrizesEx2 {

	public static void main(String[] args) {
		 Scanner leia = new Scanner(System.in);
		 leia.useLocale(Locale.US);

	        // Matriz 10x4 para armazenar as notas
	        double[][] notas = new double[10][4];

	        // Vetor para armazenar as médias
	        double[] medias = new double[10];

	        // Entrada de dados
	        System.out.println("Digite as notas dos 10 alunos (4 notas para cada um):");
	        for (int i = 0; i < 10; i++) { // alunos
	            for (int j = 0; j < 4; j++) { // bimestres
	                notas[i][j] = leia.nextDouble();
	            }
	        }

	        // Cálculo das médias
	        for (int i = 0; i < 10; i++) {
	            double soma = 0;
	            for (int j = 0; j < 4; j++) {
	                soma += notas[i][j];
	            }
	            medias[i] = soma / 4.0; // média
	        }

	        // Saída: exibir as médias
	        System.out.println("\nMédias dos alunos:");
	        for (int i = 0; i < 10; i++) {
	            System.out.printf("%.1f ", medias[i]); // 1 casa decimal
	        }

	        leia.close();

	}

}
