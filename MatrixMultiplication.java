import java.util.Scanner;

public class MatrixMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rowsA = sc.nextInt();
        int colsA = sc.nextInt();
        int[][] a = new int[rowsA][colsA];
        for (int i = 0; i < rowsA; i++)
            for (int j = 0; j < colsA; j++) a[i][j] = sc.nextInt();

        int rowsB = sc.nextInt();
        int colsB = sc.nextInt();
        int[][] b = new int[rowsB][colsB];
        for (int i = 0; i < rowsB; i++)
            for (int j = 0; j < colsB; j++) b[i][j] = sc.nextInt();

        if (colsA != rowsB) {
            System.out.println("Matrix multiplication is not possible");
            return;
        }

        int[][] result = new int[rowsA][colsB];
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++)
                    result[i][j] += a[i][k] * b[k][j];
            }
        }

        for (int i = 0; i < rowsA; i++) {
            System.out.print("[");
            for (int j = 0; j < colsB; j++) {
                System.out.print(result[i][j]);
                if (j < colsB - 1) System.out.print(" ");
            }
            System.out.println("]");
        }
    }
}
