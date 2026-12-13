import java.util.Scanner;

public class SpiralMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++) matrix[i][j] = sc.nextInt();

        int top = 0, bottom = rows - 1, left = 0, right = cols - 1;
        boolean first = true;
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                if (!first) System.out.print(" ");
                System.out.print(matrix[top][i]); first = false;
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                if (!first) System.out.print(" ");
                System.out.print(matrix[i][right]); first = false;
            }
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    if (!first) System.out.print(" ");
                    System.out.print(matrix[bottom][i]); first = false;
                }
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    if (!first) System.out.print(" ");
                    System.out.print(matrix[i][left]); first = false;
                }
                left++;
            }
        }
    }
}
