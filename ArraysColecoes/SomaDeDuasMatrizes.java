package ArraysColecoes;

import java.util.Scanner;

/*
    Exercício 88:
Enunciado: Escreva um programa que leia duas matrizes 3x3 e calcule a soma entre elas,
exibindo a matriz resultante.


*/
public class SomaDeDuasMatrizes {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int[][] matrizA = new int[3][3];
        int[][] matrizB = new int[3][3];
        int[][] soma = new int[3][3];

        //preenchendo a matriz A
        System.out.println("Preenchendo a matriz A:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Digite o valor para a posição [" + i + "][" + j + "]: ");
                matrizA[i][j] = scanner.nextInt();
            }
        }

        //preenchendo a matriz B
        System.out.println("Preenchendo a matriz B:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println("Digite o valor para a posição [" + i + "][" + j + "]: ");
                matrizB[i][j] = scanner.nextInt();
            }
        }

        //somando as duas matrizes
        for (int i = 0; i< 3; i++){
            for(int j = 0; j < 3; j++){
                soma[i][j] = matrizA[i][j] + matrizB[i][j];
            }
        }

        // Exibindo a matriz resultante
        System.out.println("Soma das matrizes A e B:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(soma[i][j] + " ");
            }
            System.out.println();
        }





    }
}
