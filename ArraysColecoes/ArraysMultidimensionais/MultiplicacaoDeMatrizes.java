package ArraysColecoes.ArraysMultidimensionais;

/*
    EXERCÍCIO 87
Enunciado: Desenvolva um programa que leia duas matrizes 2x2 e calcule o produto entre
elas, exibindo o resultado.
*/

import java.util.Scanner;

public class MultiplicacaoDeMatrizes {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int[][] matrizA = new int[2][2];
        int[][] matrizB = new int[2][2];
        int[][] resultado = new int[2][2];

        // Preenchendo a matriz A
        System.out.println("Preenchendo a matriz A:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("Digite o valor para a posição [" + i +

                        "][" + j + "]: ");

                matrizA[i][j] = scanner.nextInt();
            }
        }

        // Preenchendo a matriz B
        System.out.println("Preenchendo a matriz B:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("Digite o valor para a posição [" + i +

                        "][" + j + "]: ");

                matrizB[i][j] = scanner.nextInt();
            }
        }

        // Multiplicação das matrizes A e B
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                resultado[i][j] = 0;
                for (int k = 0; k < 2; k++) {
                    resultado[i][j] += matrizA[i][k] * matrizB[k][j];
                }
            }
        }
        // Exibindo o resultado da multiplicação
        System.out.println("Resultado da multiplicação das matrizes A e B:");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(resultado[i][j] + " ");
            }
            System.out.println();
        }


    }
}
