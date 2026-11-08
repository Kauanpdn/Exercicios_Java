package ArraysColecoes.ArraysMultidimensionais;

/*
    EXERCÍCIO 86
Enunciado: Crie um programa que leia uma matriz 4x4 e exiba os elementos da diagonal
principal e da diagonal secundária.


*/

import java.util.Scanner;

public class DiagonalPrincipalESecundaria {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int[][] matriz = new int[4][4];

// Preenchendo a matriz
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Digite o valor para a posição [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

//Exibindo a matriz normal

        System.out.println("Matriz 4x4:");

        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

// Exibindo a diagonal principal
        System.out.println("Diagonal principal:");
        for (int i = 0; i < 4; i++) {
            System.out.println(matriz[i][i]);
        }

// Exibindo a diagonal secundária
        System.out.println("Diagonal secundária:");
        for (int i = 0; i < 4; i++) {
            System.out.println(matriz[i][3 - i]);
        }
    }
}
