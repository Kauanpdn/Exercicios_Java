package ArraysColecoes.ArraysMultidimensionais;

/*
*   Exercício 81
*
* Enunciado: Desenvolva um programa que leia uma matriz 3x3 de inteiros e calcule a soma
de todos os elementos da matriz.
*
* */

import java.util.Scanner;

public class SomaDeElementosDeUmaMatriz {

    static void main() {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        int soma = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Digite o valor para a posição [" + i + "][" + j + "]: ");

                matriz[i][j] = scanner.nextInt();
                soma += matriz[i][j];
            }
        }

        System.out.println("A soma dos elementos do array é: " + soma);

    }
}
