package ArraysColecoes.ArraysMultidimensionais;


/*
    EXERCÍCIO 84
Enunciado: Desenvolva um programa que permita ao usuário preencher uma matriz 4x4
com valores inteiros. O programa deve pedir ao usuário um número para buscar na matriz e
informar em qual posição ele foi encontrado (linha e coluna).
 */

import java.util.Scanner;

public class BuscaEmUmaMatriz {
    static void main() {

        Scanner scanner = new Scanner (System.in);
        int[][] matriz = new int [4][4];

        for (int i = 0; i < 4; i++){
            for (int j = 0; j < 4; j++){
                System.out.print("Digite o valor para a posição [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        System.out.print("Digite o número para buscar: ");
        int numero = scanner.nextInt();
        boolean encontrado = false;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (matriz[i][j] == numero) {
                    System.out.println("Número encontrado na posição ["

                            + i + "][" + j + "]");

                    encontrado = true;
                }
            }
        }
        if (!encontrado) {
            System.out.println("Número não encontrado na matriz.");
        }


    }
}
