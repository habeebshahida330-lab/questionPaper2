import java.util.Scanner;

public class TransposeSymmetric {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] matrix = new int[rows][cols];

        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++) matrix[i][j] = sc.nextInt();

        int[][] transpose = new int[cols][rows];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++) transpose[j][i] = matrix[i][j];

        System.out.println("Transpose:");
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++)
                System.out.print(transpose[i][j] + (j < rows - 1 ? " " : ""));
            System.out.println();
        }

        boolean symmetric = rows == cols;
        if (symmetric) {
            for (int i = 0; i < rows && symmetric; i++)
                for (int j = 0; j < cols; j++)
                    if (matrix[i][j] != matrix[j][i]) symmetric = false;
        }
        System.out.println("Symmetric: " + (symmetric ? "Yes" : "No"));
    }
}
