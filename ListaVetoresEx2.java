package vetores;

import java.util.Scanner;

public class ListaVetoresEx2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
        
        int[] vetor = new int[10];
        int soma = 0;
        
        // Entrada de dados
        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = leia.nextInt();
        }
        
        // Elementos nos índices ímpares
        System.out.print("\nElementos nos índices ímpares: ");
        for (int i = 0; i < vetor.length; i++) {
            if (i % 2 != 0) { // índice ímpar
                System.out.print(vetor[i] + " ");
            }
        }
        
        // Elementos pares
        System.out.print("\n\nElementos pares: ");
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] % 2 == 0) { // valor par
                System.out.print(vetor[i] + " ");
            }
        }
        
        // Soma e Média
        for (int i = 0; i < vetor.length; i++) {
            soma += vetor[i];
        }
        double media = (double) soma / vetor.length;
        
        System.out.println("\n\nSoma: " + soma);
        System.out.printf("Média: %.2f\n", media);
        
        leia.close();

	}

}
