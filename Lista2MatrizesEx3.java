package vetores;

import java.util.Scanner;

public class Lista2MatrizesEx3 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        // Entrada de dados
        System.out.println("Digite os elementos da matriz 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = leia.nextInt();
            }
        }

        // Diagonal principal e secundária
        int somaPrincipal = 0;
        int somaSecundaria = 0;

        System.out.print("\nElementos da Diagonal Principal: ");
        for (int indice = 0; indice < 3; indice++) {
            System.out.print(matriz[indice][indice] + " ");
            somaPrincipal += matriz[indice][indice];
        }

        System.out.print("\nElementos da Diagonal Secundária: ");
        for (int indice = 0; indice < 3; indice++) {
            System.out.print(matriz[indice][2 - indice] + " ");
            somaSecundaria += matriz[indice][2 - indice];
        }

        // Saída final
        System.out.println("\n\nSoma dos Elementos da Diagonal Principal: " + somaPrincipal);
        System.out.println("Soma dos Elementos da Diagonal Secundária: " + somaSecundaria);

        leia.close();

	}

}
