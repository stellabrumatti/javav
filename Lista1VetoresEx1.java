package vetores;

import java.util.Scanner;

public class Lista1VetoresEx1 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);

        // Vetor fixo com 10 elementos
        int[] vetor = {2, 5, 1, 3, 4, 9, 7, 8, 10, 6};

        // Mostrando índices e valores do vetor
        System.out.println("Índice\tValor");
        for (int i = 0; i < vetor.length; i++) {
            System.out.println(i + "\t" + vetor[i]);
        }

        // Entrada de dados
        System.out.print("\nDigite o número que você deseja encontrar: ");
        int numero = leia.nextInt();

        // Variável de controle
        boolean encontrado = false;

        // Busca no vetor
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] == numero) {
                System.out.println("O número " + numero + " está localizado na posição: " + i);
                encontrado = true;
                break;
            }
        }

        // Caso não tenha encontrado
        if (!encontrado) {
            System.out.println("O número " + numero + " não foi encontrado!");
        }

        leia.close();

	}

}
