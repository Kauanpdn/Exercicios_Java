package ArraysColecoes.ArraysMultidimensionais;

/*

    EXERCÍCIO 85
   Enunciado: Escreva um programa que leia uma matriz 3x3 e exiba a sua matriz transposta
(inversão das linhas com as colunas).

*/

import java.util.Scanner;

public class MatrizTransporta {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int[][] matriz = new int[3][3];
        int[][] matrizTransport = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Digite o valor para a posição [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
                matrizTransport[j][i] = matriz[i][j];
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrizTransport[i][j] + " ");
            }
            System.out.println();
        }
    }
}
