package ArraysColecoes.ArraysMultidimensionais;

/* EXERCÍCIO 84
*Enunciado: Crie um programa que gere e exiba uma matriz identidade 4x4 (valores 1 na
diagonal principal e 0 nos outros elementos).
*/
public class MatrizIdentidade {
    static void main() {
        int[][] matriz = new int[4][4];
        int[][][] matriz2 = new int[4][4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
               if (i == j) {
                   matriz[i][j] = 1;
               }else {
                   matriz[i][j] = 0;
               }
            }
        }


        System.out.println("Matriz identidade 4x4:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }


        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 4; k++) {
                    if (i == k && j == k) {
                        matriz2[i][j][k] = 1;
                    }else {
                        matriz2[i][j][k] = 0;
                    }
                }
            }
        }

        System.out.println("Matriz identidade 4x4:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
               for (int k = 0; k < 4; k++) {
                    System.out.print(matriz2[i][j][k] + " ");
               }
            }
            System.out.println();
        }

    }
}
