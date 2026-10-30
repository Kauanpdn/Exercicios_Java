package ArraysColecoes.ArraysMultidimensionais;

/*
*   Exerício 82
*Enunciado: Escreva um programa que leia uma matriz 3x3 e exiba a soma dos elementos
de cada linha e de cada coluna.
*
*
* */

import java.util.Scanner;

public class SomaDasLinhasColunas {
    static void main() {
        Scanner sc = new Scanner(System.in);

        int [][] matriz = new int[3][3];
        int [] somaLinhas = new int[3];
        int [] somaColunas = new int[3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Digite o valor para a posição [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
                somaLinhas[i] += matriz[i][j];
                somaColunas[j] += matriz[i][j];
            }
        }

        // Exibindo a soma das linhas
        for (int i = 0; i < 3; i++) {
            System.out.println("Soma da linha " + i + ": " +

                    somaLinhas[i]);
        }

        // Exibindo a soma das colunas
        for (int j = 0; j < 3; j++) {
            System.out.println("Soma da coluna " + j + ": " +

                    somaColunas[j]);
        }
    }
}
