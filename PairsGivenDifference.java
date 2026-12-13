import java.util.Scanner;

public class PairsGivenDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();
        int difference = sc.nextInt();

        boolean first = true;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (Math.abs(values[i] - values[j]) == difference) {
                    if (!first) System.out.print(", ");
                    int x = values[i], y = values[j];
                    if (x > y) { int temp = x; x = y; y = temp; }
                    System.out.print("(" + x + "," + y + ")");
                    first = false;
                }
            }
        }
        if (first) System.out.print("No pairs");
    }
}
