import java.util.Random;

public class DiagonalPrincipal {
    public static void main(String[] args) {
        int[][] matriz = new int[4][4];
        Random random = new Random();

        //  matriz com números aleatórios entre 1 e 100
        System.out.println("Matriz 4x4:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                matriz[i][j] = random.nextInt(100) + 1;
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        //  elementos da diagonal principal
        System.out.println("Elementos da diagonal principal:");
        for (int i = 0; i < 4; i++) {
            System.out.println("matriz[" + i + "][" + i + "] = " + matriz[i][i]);
        }
    }
}